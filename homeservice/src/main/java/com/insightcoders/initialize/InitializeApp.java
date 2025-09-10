package com.insightcoders.initialize;

import com.insightcoders.controller.LoginController;
import com.insightcoders.controller.UserSignupController;
import com.insightcoders.controller.VendorSingupController;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class InitializeApp extends Application{
    /*Author - Ruchira Malwade
     *The Entry Point for all javafx apllications
     */
    private Stage primaryStage;
    private Scene loginScene, vendorSignupScene, userSignupScene;

    private LoginController loginController;
    private VendorSingupController vendorSingupController;
    private UserSignupController userSignupController;

    @Override
    public void start(Stage primaryStage){

        this.primaryStage = primaryStage;

        // Intialize pages
        loginController = new LoginController(this, primaryStage);
        vendorSingupController = new VendorSingupController(this, primaryStage);
        userSignupController = new UserSignupController(this);

        // homePage = new HomePage(this);
        primaryStage.setScene(loginController.loginScene());
        primaryStage.setTitle("Urban Ease");
        primaryStage.getIcons().add(new Image("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\logo.jpg"));
        primaryStage.setMaximized(true);
        primaryStage.show();
    }

    // method for navigating to Login Page

    public void navigateToLoginPage(){
        loginScene = loginController.loginScene();
        primaryStage.setScene(loginScene);
    }

    //metho for navigating to home page

    public void navigateToUserSignupPage(){
        userSignupScene = userSignupController.userSignupScene();
        primaryStage.setScene(userSignupScene);
    }

    public void navigateToVendorSignupPage(){
        vendorSignupScene = vendorSingupController.vendorSignupScene();
        primaryStage.setScene(vendorSignupScene);
    }
}
