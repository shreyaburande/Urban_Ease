package com.insightcoders.controller;

import java.io.File;
import java.util.HashMap;
import java.util.Map;


import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.UserRecord;
import com.insightcoders.firebase.DataService;
import com.insightcoders.initialize.InitializeApp;
import com.insightcoders.modules.categories.VendorList;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class VendorSingupController {
    private InitializeApp app;
    private Scene vendorSignupScene;
    private Stage primaryStage;
    private ImageView imageView = new ImageView();
    private VendorList vendorList;
    private String imageUrl = "file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\vendorProfile.png";

    public VendorSingupController(InitializeApp app, Stage primaryStage){
        this.app = app;
        this.primaryStage = primaryStage;
        createVendorSignupScene();
    }

    public void createVendorSignupScene() {
        Label label = new Label("Vendor Sign Up");
        label.setFont(new Font(50));
        label.setTextFill(Color.BLACK);

        Label fisrtNameLabel = new Label("First name:");
        fisrtNameLabel.setFont(new Font(20));
        fisrtNameLabel.setTextFill(Color.BLACK);
        TextField firstName = new TextField();
        firstName.setPromptText("Rajat");
        firstName.setFont(new Font(20));
        firstName.setMaxSize(400,200);
        firstName.setStyle("-fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0px 0px 1px 0px;");

        Label lastNameLabel = new Label("Last name:");
        lastNameLabel.setFont(new Font(20));
        lastNameLabel.setTextFill(Color.BLACK);
        TextField lastName = new TextField();
        lastName.setPromptText("Sharma");
        lastName.setFont(new Font(20));
        lastName.setMaxSize(400,200);
        lastName.setStyle("-fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0px 0px 1px 0px;");

        Label phoneNoLabel = new Label("Phone Number:");
        phoneNoLabel.setFont(new Font(15));
        phoneNoLabel.setTextFill(Color.BLACK);
        TextField phoneNumber = new TextField();
        phoneNumber.setPromptText("1234567890");
        phoneNumber.setFont(new Font(15));
        phoneNumber.setMaxSize(400,200);
        phoneNumber.setStyle("-fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0px 0px 1px 0px;");

        Label emailLabel = new Label("Email Id:");
        emailLabel.setFont(new Font(20));
        emailLabel.setTextFill(Color.BLACK);
        TextField emailField = new TextField();
        emailField.setPromptText("example@gmail.com");
        emailField.setFont(new Font(20));
        emailField.setMaxSize(400,200);
        emailField.setStyle("-fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0px 0px 1px 0px;");

        Label passwordLabel = new Label("Create Password:");
        passwordLabel.setFont(new Font(20));
        passwordLabel.setTextFill(Color.BLACK);
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Pass@123");
        passwordField.setFont(new Font(20));
        passwordField.setMaxSize(400,200);
        passwordField.setStyle("-fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0px 0px 1px 0px;");

        Label aadhaarLabel = new Label("Aadhaar No:");
        aadhaarLabel.setFont(new Font(20));
        aadhaarLabel.setTextFill(Color.BLACK);
        TextField aadhaarField = new TextField();
        aadhaarField.setPromptText("123456789012");
        aadhaarField.setFont(new Font(20));
        aadhaarField.setMaxSize(400,200);
        aadhaarField.setStyle("-fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0px 0px 1px 0px;");

        Label workLabel = new Label("Select Work:");
        workLabel.setFont(new Font(20));
        workLabel.setTextFill(Color.BLACK);

        ComboBox<String> workComboBox = new ComboBox<>();
        workComboBox.getItems().addAll("AC Repair & Installation", "CCTV Repair & Installation", "Fan Repair","Fridge Repair","TV Repair", "Washing Machine Repair", "Water Tank Cleaning","Valve Repairing","Pipe Repairing","Pipe Installation","Sink Repairing","Water Purifier","Painting","Carpentering","Interier Design","Fabrication","Cockroach Pest Control","Flies Pest Control","Ant Pest Control","Rat Pest Control","Planting","Pruning","Cleaning","Herbicide","Car Cleaning","House Cleaning","Sofa Cleaning","Bike Cleaning");
        workComboBox.setPrefSize(300, 30);
        workComboBox.setStyle("-fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0px 0px 1px 0px;");

        Label cityLabel = new Label("Select City:");
        cityLabel.setFont(new Font(20));
        cityLabel.setTextFill(Color.BLACK);
        ComboBox<String> cityComboBox = new ComboBox<>();
        cityComboBox.getItems().addAll("AHMEDABAD", "BANGLORE", "BHOPAL","BHUBANESHWAR","CHANDIGARH", "CHENNAI", "DELHI","GURGAON","HYDRABAD","INDORE","JAIPUR","KOLKATA","KOTA","MUMBAI","MYSURU","NASHIK","NAGPUR","NANDED","NOIDA","PUNE","SURAT","VISAKHAPATNAM");
        cityComboBox.setPrefSize(300, 30);
        cityComboBox.setStyle("-fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0px 0px 1px 0px;");

        Button selectImageButton = new Button("Upload Image");
        selectImageButton.setPrefWidth(300);
        selectImageButton.setFont(new Font(20));
        selectImageButton.setStyle("-fx-background-color: #070709;-fx-background-radius: 5em");
        selectImageButton.setTextFill(Color.WHITE);
        selectImageButton.setOnAction(e -> imageUrl = selectImage());
        
        CheckBox termsBox = new CheckBox("I agree with all Terms & Conditions");

        Button signUpButton = new Button("Sign Up");
        signUpButton.setStyle("-fx-background-radius: 5em; -fx-background-color:#070709");
        signUpButton.setTextFill(Color.WHITE);
        signUpButton.setPrefWidth(150);
        signUpButton.setFont(new Font(20));

        Button loginButton = new Button("Login");
        loginButton.setStyle("-fx-background-radius: 5em; -fx-background-color:#070709");
        loginButton.setTextFill(Color.WHITE);
        loginButton.setPrefWidth(150);
        loginButton.setFont(new Font(20));

        signUpButton.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent event){
                if(firstName.getText().isEmpty() || lastName.getText().isEmpty()){
                    showAlert(Alert.AlertType.ERROR, "Form Error!", "Please Enter your full name");
                }
                else if(phoneNumber.getText().isEmpty()){
                    showAlert(Alert.AlertType.ERROR, "Form Error!", "Please Enter your phone number");
                }
                else if(emailField.getText().isEmpty()){
                    showAlert(Alert.AlertType.ERROR, "Form Error!",
                            "Please enter your email id");
                    return;
                }
                else if(passwordField.getText().isEmpty()){
                    showAlert(Alert.AlertType.ERROR, "Form Error!",
                            "Please enter a password");
                    return;
                }else if(imageUrl == null){
                    showAlert(Alert.AlertType.ERROR, "Form Error!", "Please Select and Upload Image");
                }else{
                    handleSignup(firstName.getText(), lastName.getText(), phoneNumber.getText(), emailField.getText(), passwordField.getText(), aadhaarField.getText(), workComboBox.getValue(), cityComboBox.getValue(), imageUrl);
                }
            }
        });
        signUpButton.setOnMouseEntered(event -> {
            signUpButton.setStyle("-fx-background-radius: 5em;-fx-background-color: #FFC125;");
        });
        signUpButton.setOnMouseExited(event -> {
            signUpButton.setStyle("-fx-background-radius: 5em;-fx-background-color: #070709;");
        });

        loginButton.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent event){
                app.navigateToLoginPage();
            }
        });
        loginButton.setOnMouseEntered(event -> {
            loginButton.setStyle("-fx-background-radius: 5em;-fx-background-color: #FFC125;");
        });
        loginButton.setOnMouseExited(event -> {
            loginButton.setStyle("-fx-background-radius: 5em;-fx-background-color: #070709;");
        });

        VBox firstNameBox = new VBox(5, fisrtNameLabel, firstName);
        VBox lastNameBox = new VBox(5, lastNameLabel, lastName);
        HBox nameBox = new HBox(10, firstNameBox, lastNameBox);
        nameBox.setPadding(new Insets(10,20,0,20));
        HBox numberBox = new HBox(15, phoneNoLabel, phoneNumber);
        numberBox.setPadding(new Insets(10,20,0,20));
        HBox emailBox = new HBox(15, emailLabel, emailField);
        emailBox.setPadding(new Insets(10,20,0,20));
        HBox passBox = new HBox(15, passwordLabel, passwordField);
        passBox.setPadding(new Insets(10,20,0,20));
        HBox aadhaarBox = new HBox(15, aadhaarLabel, aadhaarField);
        aadhaarBox.setPadding(new Insets(10,20,0,20));
        HBox workBox = new HBox(15, workLabel, workComboBox);
        workBox.setPadding(new Insets(10,0,0,20));
        HBox cityBox = new HBox(15, cityLabel, cityComboBox);
        cityBox.setPadding(new Insets(10,0,0,20));
        HBox buttonBox = new HBox(20, loginButton, signUpButton);
        buttonBox.setPadding(new Insets(20, 20, 0, 20));
        buttonBox.setAlignment(Pos.CENTER);
        
        DropShadow dropShadow = new DropShadow();
        dropShadow.setColor(javafx.scene.paint.Color.BLACK); // Shadow color
        dropShadow.setOffsetX(5); // Shadow offset (right)
        dropShadow.setOffsetY(5); // Shadow offset (bottom)
        dropShadow.setRadius(10); // Shadow blur radius
        dropShadow.setSpread(0); 
        
        VBox vBox = new VBox(5,label, nameBox, numberBox, emailBox, passBox, aadhaarBox, workBox, cityBox, selectImageButton, termsBox, buttonBox);
        vBox.setAlignment(Pos.CENTER);
        vBox.setStyle("-fx-background-color: rgba(255, 255, 255, 0.8);-fx-background-radius: 70px 0 70px 0;");
        vBox.setPrefSize(500, 400);
        vBox.setEffect(dropShadow);
       
        Image image = new Image("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\copyimg.jpg",1300,700,false,true);
        BackgroundImage backgroundImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, BackgroundSize.DEFAULT);
        Background background = new Background(backgroundImage);

        HBox signupRoot = new HBox( vBox);
        signupRoot.setBackground(background);
        signupRoot.setPadding(new Insets(10,0,50,50));
        signupRoot.setAlignment(Pos.CENTER);
        vendorSignupScene = new Scene(signupRoot,1300,700);
    }

    public Scene vendorSignupScene(){
        return vendorSignupScene;
    }
    
    private String selectImage() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));

        File selectedFile = fileChooser.showOpenDialog(primaryStage);
        if(selectedFile != null){
            String imagePath = DataService.uploadImage(selectedFile.getPath(),selectedFile.getName());

            if(imagePath != null){
                System.out.println(imagePath);
                // Image vendorImg = new Image(imageUrl);
                // vendorList.setVendorImg(imageUrl);
                return imagePath;
            }
        }
        return imageUrl;
    }

    private void handleSignup(String firstname, String lastname,String phonenumber, String email, String password, String aadhaar, String work, String city, String imageUrl){
        DataService dataService;
        if(signUp(email,password)==true){
            try{
                dataService = new DataService();
                Map<String, Object> data = new HashMap<>();
                data.put("firstname", firstname);
                data.put("lastname", lastname);
                data.put("phonenumber", phonenumber);
                data.put("email", email);
                data.put("password", password);
                data.put("aadhaarNo", aadhaar);
                data.put("work", work);
                data.put("city", city);
                data.put("imageUrl", imageUrl);

                dataService.addData("vendors", email, data);
                System.out.println("Vendor registered successfully!");
                
                app.navigateToLoginPage();
            }catch(Exception ex){
                ex.printStackTrace();
            }
        }else{
            System.out.println("Try Again!");
        }
    }
    public static void infoBox(String infoMessage, String headerText, String title){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setContentText(infoMessage);
        alert.setTitle(title);
        alert.setHeaderText(headerText);
        alert.showAndWait();
    }

    private static void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.show();
    }

    public boolean signUp(String email, String password) {

        try{
            UserRecord.CreateRequest request = new UserRecord.CreateRequest()
                .setEmail(email)
                .setPassword(password)
                .setDisabled(false);

            UserRecord userRecord = FirebaseAuth.getInstance().createUser(request);
            System.out.println("Successfully created vendor: " + userRecord.getUid());
            showAlert(AlertType.INFORMATION, "Success", "Vendor created successfully.");
            return true;
        }catch(FirebaseAuthException e){
            e.printStackTrace();
            showAlert(AlertType.ERROR, "Error", "Failed to create vendor: " + e.getMessage());
            return false;
        }
    }
}
