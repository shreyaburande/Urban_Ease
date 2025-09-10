package com.insightcoders.controller;

import java.util.concurrent.ExecutionException;
import java.util.prefs.Preferences;

import com.insightcoders.firebase.DataService;
import com.insightcoders.initialize.InitializeApp;
import com.insightcoders.modules.HomePage;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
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
import javafx.stage.Stage;

public class LoginController{
    private Preferences prefs = Preferences.userNodeForPackage(LoginController.class);
    private InitializeApp app;

    private HomePage homePage;
    
    private Scene homePageScene;
    private Scene loginScene;
    private DataService dataService;
    private Stage primaryStage;
    public static String key;
    Button loginButton;
/*
 * Author - Ruchira Malwade
 * Constructor - LoginController with parameter Stage
 */
    public LoginController(InitializeApp app, Stage primaryStage) {
        this.app = app;
        this.primaryStage = primaryStage;
        dataService = new DataService();
        createLoginScene();
    }

    public LoginController(Stage primaryStage) {
        this.primaryStage = primaryStage;
        createLoginScene();
    }

    /*
 * Author - Ruchira Malwade
 * Method - to initialize login scene 
 */
    public void createLoginScene(){
        Label label = new Label("𝙐𝙧𝙗𝙖𝙣 𝙀𝙖𝙨𝙚");
        label.setFont(new Font(40));
        label.setTextFill(Color.GOLDENROD);

        Label userName = new Label("Username :");
        userName.setFont(new Font(20));
        userName.setTextFill(Color.BLACK);
        TextField emailField = new TextField();
        emailField.setPromptText
        ("example@gmail.com");
        emailField.setFont(new Font(20));
        emailField.setMaxSize(400,300);
        emailField.setStyle("-fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0px 0px 1px 0px;");
        Label password = new Label("Password :");
        password.setFont(new Font(20));
        password.setTextFill(Color.BLACK);
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Pass@123");
        passwordField.setFont(new Font(20));
        passwordField.setMaxSize(400,300);
        passwordField.setStyle("-fx-background-color: transparent; -fx-border-color: black; -fx-border-width: 0px 0px 1px 0px;");

        CheckBox rememberMe = new CheckBox("Remember Me");
        rememberMe.setTextFill(Color.BLACK);
       
        String rememberedName = prefs.get("username","");
        String rememberedPass = prefs.get("password","");
        emailField.setText(rememberedName);
        passwordField.setText(rememberedPass);

        rememberMe.setOnAction( e ->{
            if(rememberMe.isSelected()){
                prefs.put("username", emailField.getText());
                prefs.put("password", passwordField.getText());
            }else{
                prefs.remove("username");
                prefs.remove("password");
            }
        });

        loginButton = new Button("Log In");
        loginButton.setStyle("-fx-background-radius: 5em; -fx-background-color:#070709");
        loginButton.setTextFill(Color.WHITE);
        loginButton.setPrefWidth(300);
        loginButton.setFont(new Font(20));

        Label signupLabel = new Label("Don't have an account?");
        signupLabel.setTextFill(Color.BLACK);
        Button signUpButton1 = new Button("Signup as User");
        signUpButton1.setStyle("-fx-background-radius: 5em;-fx-background-color:#070709");
        signUpButton1.setTextFill(Color.WHITE);
        signUpButton1.setPrefWidth(300);
        signUpButton1.setFont(new Font(20));

        Button signUpButton2 = new Button("Signup as Vendor");
        signUpButton2.setStyle("-fx-background-radius: 5em;-fx-background-color:#070709");
        signUpButton2.setTextFill(Color.WHITE);
        signUpButton2.setPrefWidth(300);
        signUpButton2.setFont(new Font(20));

        loginButton.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent event){
                if(emailField.getText().isEmpty()){
                    infoBox("Please enter your email", null, "Failed");
                }else if(passwordField.getText().isEmpty()){
                    infoBox("Please enter your password", null, "Failed");
                }else{
                    handleLoginUser(emailField.getText(),passwordField.getText());
                    // emailField.clear();
                    // passwordField.clear();
                }
            }
        });
        loginButton.setOnMouseEntered(event -> {
            loginButton.setStyle("-fx-background-radius: 5em;-fx-background-color: #FFC125;");
        });
        loginButton.setOnMouseExited(event -> {
            loginButton.setStyle("-fx-background-radius: 5em;-fx-background-color: #070709;");
        });

        signUpButton1.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent event){
                app.navigateToUserSignupPage();
                emailField.clear();
                passwordField.clear();
            }
        });
        signUpButton1.setOnMouseEntered(event -> {
            signUpButton1.setStyle("-fx-background-radius: 5em;-fx-background-color: #FFC125;");
        });
        signUpButton1.setOnMouseExited(event -> {
            signUpButton1.setStyle("-fx-background-radius: 5em;-fx-background-color: #070709;");
        });

        signUpButton2.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent event){
                app.navigateToVendorSignupPage();
                emailField.clear();
                passwordField.clear();
            }
        });
        signUpButton2.setOnMouseEntered(event -> {
            signUpButton2.setStyle("-fx-background-radius: 5em;-fx-background-color: #FFC125;");
        });
        signUpButton2.setOnMouseExited(event -> {
            signUpButton2.setStyle("-fx-background-radius: 5em;-fx-background-color: #070709;");
        });


        DropShadow dropShadow = new DropShadow();
        dropShadow.setColor(javafx.scene.paint.Color.BLACK); // Shadow color
        dropShadow.setOffsetX(5); // Shadow offset (right)
        dropShadow.setOffsetY(5); // Shadow offset (bottom)
        dropShadow.setRadius(10); // Shadow blur radius
        dropShadow.setSpread(0); 

        HBox nameBox = new HBox(10, userName, emailField);
        nameBox.setAlignment(Pos.CENTER);
        HBox passBox = new HBox(10, password, passwordField);
        passBox.setAlignment(Pos.CENTER);
        VBox vBox = new VBox(20, nameBox, passBox, rememberMe, loginButton);
        vBox.setAlignment(Pos.CENTER);
        VBox signupBox = new VBox(20, signupLabel, signUpButton1, signUpButton2);
        signupBox.setAlignment(Pos.CENTER);

        VBox pane = new VBox(30, label, vBox, signupBox);
        pane.setAlignment(Pos.CENTER);
        pane.setStyle("-fx-background-color: rgba(255, 255, 255, 0.8);-fx-background-radius: 70px 0 70px 0;");
        pane.setPrefSize(500, 800);
        pane.setEffect(dropShadow);

        Image image = new Image("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\copyimg.jpg",1300,700,false,true);
        BackgroundImage backgroundImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, BackgroundSize.DEFAULT);
        Background background = new Background(backgroundImage);

        HBox root = new HBox(pane);
        root.setBackground(background);
        root.setPadding(new Insets(50,0,50,50));
        root.setAlignment(Pos.CENTER);
        loginScene = new Scene(root,1300,700);
    }

    public Scene loginScene(){
        return loginScene;
    }

    public static void infoBox(String infoMessage, String headerText, String title){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setContentText(infoMessage);
        alert.setTitle(title);
        alert.setHeaderText(headerText);
        alert.showAndWait();
    }

    private void handleLoginUser(String username, String password){
        try{
            if(dataService.authenticateUser(username, password)){
                key = username;
                navigateToHomePage();
            }else if(dataService.authenticateVendor(username, password)){
                key = username;
                navigateToHomePage();
            }else{
                infoBox("Invalid Credentials", null, "Failed");
                System.out.println("Invalid Credentials");
                key = null;
            }
        }catch(ExecutionException | InterruptedException ex){
            ex.printStackTrace();
        }
    }

    public void navigateToHomePage(){
        homePage = new HomePage(this, primaryStage);
        homePageScene = homePage.homePageScene();
        primaryStage.setScene(homePageScene);
    }
}
