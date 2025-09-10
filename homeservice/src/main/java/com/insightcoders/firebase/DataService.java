package com.insightcoders.firebase;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import org.json.JSONObject;

import com.google.api.core.ApiFuture;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.Query;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.WriteResult;
import com.google.cloud.storage.Acl;
import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;
import com.google.firebase.cloud.FirestoreClient;
import com.insightcoders.modules.categories.VendorList;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;

public class DataService {
     private static Firestore db;
     private static FileInputStream serviceAccount;
     private static final String BUCKET_NAME = "homeservices-4aa5b.appspot.com";
     
     static{
        try{
            initializeFirebase();
        }catch(IOException e){
            e.printStackTrace();
        }
     }

    @SuppressWarnings("deprecation")
    private static void initializeFirebase()throws IOException{
        serviceAccount = new FileInputStream("javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\resources\\fx-firebase.json");

        FirebaseOptions options = new FirebaseOptions.Builder()
            .setCredentials(GoogleCredentials.fromStream(serviceAccount))
            .setDatabaseUrl("https://homeservices-4aa5b-default-rtdb.asia-southeast1.firebasedatabase.app/")
            .build();

        FirebaseApp.initializeApp(options);

        db = FirestoreClient.getFirestore();
    }

    public static String uploadImage(String localFilePath, String uploadFileName){
        try{
            serviceAccount = new FileInputStream("javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\resources\\fx-firebase.json");
            Storage storage = StorageOptions.newBuilder()
            .setCredentials(GoogleCredentials.fromStream(serviceAccount)) 
            .build()
            .getService();
            Path path = Paths.get(localFilePath);
            byte[] bytes = Files.readAllBytes(path);

            BlobId blobId = BlobId.of(BUCKET_NAME, uploadFileName);
            BlobInfo blobInfo = BlobInfo.newBuilder(blobId).setContentType("image/jpeg")
            .setAcl(Arrays.asList(Acl.of(Acl.User.ofAllUsers(),Acl.Role.READER)))
            .build();

            storage.create(blobInfo, bytes);

           return "https://storage.googleapis.com/" + BUCKET_NAME + "/" + uploadFileName;
        }catch(IOException e){
            e.printStackTrace();
            return null;
        }
    }
    public void addData(String collection, String document, Map<String, Object> data) throws ExecutionException, InterruptedException{
        DocumentReference docRef = db.collection(collection).document(document);
        ApiFuture<WriteResult> result = docRef.set(data);
        result.get();
    }

    public DocumentSnapshot getData(String collection, String document) throws ExecutionException, InterruptedException {
        try{
            DocumentReference docRef = db.collection(collection).document(document);
            ApiFuture<DocumentSnapshot> future = docRef.get();
            return future.get();
        }catch(Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public List<VendorList> getDataList(String collection) throws ExecutionException, InterruptedException {
        try{
            CollectionReference colRef = db.collection("vendors");
            ApiFuture<QuerySnapshot> future = colRef.get();
            QuerySnapshot querySnapshot = future.get();

            List<QueryDocumentSnapshot> documents = querySnapshot.getDocuments();
            List<VendorList> dataList = new ArrayList<>();
            
            for(QueryDocumentSnapshot document : documents){
                VendorList vendor = document.toObject(VendorList.class);
                dataList.add(vendor);   
            }
            return dataList;
        }catch(Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public List<VendorList> getDataList(String collection, String work) throws ExecutionException, InterruptedException {
        try{
            CollectionReference colRef = db.collection("vendors");

            Query query = colRef.whereEqualTo("work", work);

            ApiFuture<QuerySnapshot> future = query.get();
            QuerySnapshot querySnapshot = future.get();

            List<QueryDocumentSnapshot> documents = querySnapshot.getDocuments();
            List<VendorList> dataList = new ArrayList<>();
            
            for(QueryDocumentSnapshot document : documents){
                VendorList vendor = document.toObject(VendorList.class);
                dataList.add(vendor);    
            }
            return dataList;
        }catch(Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    // public List<VendorList> getSearchVendor(String key) throws ExecutionException, InterruptedException{
    //    CollectionReference players = db.collection("vendors");
    //    Query firstNameQuery = players.whereEqualTo("firstname", key);
    //    Query lastNameQuery = players.whereEqualTo("lastname", key);
    //    Query cityQuery = players.whereEqualTo("city", key);
    //    ApiFuture<QuerySnapshot> fnameQuerySnapshot = firstNameQuery.get();
    //    ApiFuture<QuerySnapshot> lnameQuerySnapshot = lastNameQuery.get();
    //    ApiFuture<QuerySnapshot> cityQuerySnapshot = cityQuery.get();

    //    List<QueryDocumentSnapshot> fnameDocuments = fnameQuerySnapshot.get().getDocuments();
    //    List<QueryDocumentSnapshot> lnameDocuments = lnameQuerySnapshot.get().getDocuments();
    //    List<QueryDocumentSnapshot> cityDocumnets = cityQuerySnapshot.get().getDocuments();

    //    Set<DocumentSnapshot> uniqueDocuments = new HashSet<>();
    //    uniqueDocuments.addAll(fnameDocuments);
    //    uniqueDocuments.addAll(lnameDocuments);
    //    uniqueDocuments.addAll(cityDocumnets);

    //    List<VendorList> vendorList = new ArrayList<>();
    //    for(DocumentSnapshot document : uniqueDocuments){
    //     if(document.exists()){
    //         VendorList vendor = document.toObject(VendorList.class);
    //         vendorList.add(vendor);
    //     }
    //    }
    //    return vendorList;
    // }

    public boolean authenticateUser(String username, String password) throws ExecutionException, InterruptedException{
        try{
            
            String apikey = "AIzaSyDjF4Pqzlc2tkjSexLFUYGcGLJy5-Gza2o";

            URL url = new URL("https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key="+ apikey);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setDoOutput(true);    

            JSONObject jsonRequest = new JSONObject();
            jsonRequest.put("email", username);
            jsonRequest.put("password", password);
            jsonRequest.put("returnSecureToken", true);

            try(OutputStream os = conn.getOutputStream()){
                byte[] input = jsonRequest.toString().getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }

            if(conn.getResponseCode() == 200){
                DocumentSnapshot document = db.collection("users").document(username).get().get();
                if(document.exists()){
                    String storePassword = document.getString("password");
                    return password.equals(storePassword);
                }
            }
            
            return false;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean authenticateVendor(String username, String password) throws ExecutionException, InterruptedException{
        try{
            String apikey = "AIzaSyDjF4Pqzlc2tkjSexLFUYGcGLJy5-Gza2o";

            URL url = new URL("https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key="+ apikey);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setDoOutput(true);    

            JSONObject jsonRequest = new JSONObject();
            jsonRequest.put("email", username);
            jsonRequest.put("password", password);
            jsonRequest.put("returnSecureToken", true);

            try(OutputStream os = conn.getOutputStream()){
                byte[] input = jsonRequest.toString().getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }

            if(conn.getResponseCode() == 200){
                DocumentSnapshot document = db.collection("vendors").document(username).get().get();
                if(document.exists()){
                    String storePassword = document.getString("password");
                    return password.equals(storePassword);
                }
            }
            
            return false;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
}
