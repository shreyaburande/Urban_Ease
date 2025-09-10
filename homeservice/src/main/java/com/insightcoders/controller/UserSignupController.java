package com.insightcoders.controller;

import java.util.HashMap;
import java.util.Map;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.UserRecord;
import com.insightcoders.firebase.DataService;
import com.insightcoders.initialize.InitializeApp;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;

public class UserSignupController {
    private InitializeApp app;
    private Scene userSignupScene;

    public UserSignupController(InitializeApp app) {
        this.app = app;
        createUserSignupScene();
    }

    public void createUserSignupScene() {
        Label label = new Label("Sign Up");
        label.setFont(new Font(50));
        label.setTextFill(Color.BLACK);

        Label fisrtNameLabel = new Label("First name:");
        fisrtNameLabel.setFont(new Font(20));
        fisrtNameLabel.setTextFill(Color.BLACK);
        TextField firstName = new TextField();
        firstName.setPromptText("Rajat");
        firstName.setFont(new Font(20));
        firstName.setMaxSize(400,300);
        firstName.setStyle("-fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0px 0px 1px 0px;");

        Label lastNameLabel = new Label("Last name:");
        lastNameLabel.setFont(new Font(20));
        lastNameLabel.setTextFill(Color.BLACK);
        TextField lastName = new TextField();
        lastName.setPromptText("Sharma");
        lastName.setFont(new Font(20));
        lastName.setMaxSize(400,300);
        lastName.setStyle("-fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0px 0px 1px 0px;");

        Label phoneNoLabel = new Label("Phone Number:");
        phoneNoLabel.setFont(new Font(20));
        phoneNoLabel.setTextFill(Color.BLACK);
        TextField phoneNumber = new TextField();
        phoneNumber.setPromptText("1234567890");
        phoneNumber.setFont(new Font(20));
        phoneNumber.setMaxSize(400,300);
        phoneNumber.setStyle("-fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0px 0px 1px 0px;");

        Label emailLabel = new Label("Username:");
        emailLabel.setFont(new Font(20));
        emailLabel.setTextFill(Color.BLACK);
        TextField emailField = new TextField();
        emailField.setPromptText("example@gmail.com");
        emailField.setFont(new Font(20));
        emailField.setMaxSize(400,300);
        emailField.setStyle("-fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0px 0px 1px 0px;");

        Label passwordLabel = new Label("Password:");
        passwordLabel.setFont(new Font(20));
        passwordLabel.setTextFill(Color.BLACK);
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Pass@123");
        passwordField.setFont(new Font(20));
        passwordField.setMaxSize(400,300);
        passwordField.setStyle("-fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0px 0px 1px 0px;");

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
                }else{
                    handleSignup(firstName.getText(), lastName.getText(), phoneNumber.getText(), emailField.getText(), passwordField.getText());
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

        VBox firstNameBox = new VBox(10, fisrtNameLabel, firstName);
        VBox lastNameBox = new VBox(10, lastNameLabel, lastName);
        HBox nameBox = new HBox(10, firstNameBox, lastNameBox);
        nameBox.setPadding(new Insets(10,20,10,20));
        HBox numberBox = new HBox(15, phoneNoLabel, phoneNumber);
        numberBox.setPadding(new Insets(10,20,10,20));
        HBox emailBox = new HBox(15, emailLabel, emailField);
        emailBox.setPadding(new Insets(10,20,10,20));
        HBox passBox = new HBox(15, passwordLabel, passwordField);
        passBox.setPadding(new Insets(10,20,10,20));
        HBox buttonBox = new HBox(20, loginButton, signUpButton);
        buttonBox.setPadding(new Insets(20, 20, 10, 20));
        buttonBox.setAlignment(Pos.CENTER);

        DropShadow dropShadow = new DropShadow();
        dropShadow.setColor(javafx.scene.paint.Color.BLACK); // Shadow color
        dropShadow.setOffsetX(5); // Shadow offset (right)
        dropShadow.setOffsetY(5); // Shadow offset (bottom)
        dropShadow.setRadius(10); // Shadow blur radius
        dropShadow.setSpread(0); 
        
        VBox vBox = new VBox(30, label, nameBox, numberBox, emailBox, passBox, buttonBox);
        vBox.setAlignment(Pos.CENTER);
        vBox.setStyle("-fx-background-color: rgba(255, 255, 255, 0.8);-fx-background-radius: 70px 0 70px 0;");
        vBox.setPrefSize(500, 400);
        vBox.setEffect(dropShadow);
       
        Image image = new Image("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\copyimg.jpg",1300,700,false,true);
        BackgroundImage backgroundImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, BackgroundSize.DEFAULT);
        Background background = new Background(backgroundImage);

        HBox signupRoot = new HBox(40, vBox);
        signupRoot.setBackground(background);
        signupRoot.setPadding(new Insets(50,0,50,50));
        signupRoot.setAlignment(Pos.CENTER);
        userSignupScene = new Scene(signupRoot,1300,700);
    }

    public Scene userSignupScene(){
        return userSignupScene;
    }
    private void handleSignup(String firstname, String lastname,String phonenumber, String email, String password){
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

                dataService.addData("users", email, data);
                System.out.println("User registered successfully!");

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
            System.out.println("Successfully created user: " + userRecord.getUid());
            showAlert(AlertType.INFORMATION, "Success", "User created successfully.");
            return true;
        }catch(FirebaseAuthException e){
            e.printStackTrace();
            showAlert(AlertType.ERROR, "Error", "Failed to create user: " + e.getMessage());
            return false;
        }
    }    
}
