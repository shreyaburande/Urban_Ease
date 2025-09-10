package com.insightcoders.modules;

import com.insightcoders.controller.LoginController;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class AboutUs {

    @SuppressWarnings("unused")
    private HomePage homePage;
    private Stage primaryStage;
    private LoginController loginController;
    AboutUs(HomePage homePage, Stage primaryStage){

        this.homePage = homePage;
        this.primaryStage =primaryStage;
        CreateAboutUsScene();
    }

    public Scene CreateAboutUsScene(){

        Image backArrow = new Image("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\backArrow.png");
        ImageView backArrowIView = new ImageView(backArrow);
        Button backButton = new Button();
        backButton.setGraphic(backArrowIView);
        backButton.setStyle("-fx-background-color:rgba(45, 94, 89, 0.9); -fx-background-radius: 20px;");
        backButton.setTextFill(Color.BLACK);
        backButton.setPrefWidth(30);
        backButton.setFont(new Font(20));
        backButton.setOnAction( e -> {
            loginController = new LoginController(primaryStage);
            loginController.navigateToHomePage();
        });

        
        Label label = new Label("𝙐𝙧𝙗𝙖𝙣 𝙀𝙖𝙨𝙚");
        label.setUnderline(true);
        label.setFont(new Font(40));
        label.setStyle("-fx-font-weight:bold; -fx-font-size:40; -fx-text-fill:GOLDENROD");
        Label projectLabel = new Label("Welcome to Urban Ease");
        projectLabel.setStyle("-fx-font-weight:bold; -fx-font-size:30; -fx-text-fill:BLACK");
      
        Text projectText = new Text("Urban Ease is about providing quick and pocket friendly home services in Urban areas to make your life easier. \nWe are dedicated to providing top-quality repair and maintanance for a wide range of services.");
        projectText.setStyle(" -fx-font-size:25; -fx-text-fill:BLACK");
        projectText.setWrappingWidth(1000);

        VBox projectDetails = new VBox(projectLabel,projectText);

        Label workDone = new Label("Concepts used in project: ");
        workDone.setStyle("-fx-font-weight:bold; -fx-font-size:30; -fx-text-fill:BLACK");

        Text workHeading = new Text("  Java Concepts:");
        workHeading.setStyle("-fx-font-weight:bold; -fx-font-size:25; -fx-text-fill:BLACK");

        Text workText = new Text("    Constructor\n    Inheritance\n    Overloading\n    Overriding\n    Lambda Function\n    UserDefined Exception\n ");
        workText.setStyle(" -fx-font-size:25; -fx-text-fill:BLACK");

        Text workHeading2 = new Text("  Firebase Services:");
        workHeading2.setStyle("-fx-font-weight:bold; -fx-font-size:25; -fx-text-fill:BLACK");

        Text workText2 = new Text("    Firebase Authentication\n    Firebase Storage\n    Firebase DataBase");
        workText2.setStyle(" -fx-font-size:25; -fx-text-fill:BLACK");


        VBox workDetails = new VBox(workDone,workHeading,workText,workHeading2,workText2);

        Image concepts = new Image("file:javafx/homeservice/src/main/java/com/insightcoders/assets/images/aboutus.png");
        ImageView conceptsIView = new ImageView(concepts);
        conceptsIView.setFitHeight(300);
        conceptsIView.setPreserveRatio(true);

        HBox conceptsHBox = new HBox(200, workDetails, conceptsIView);

        Label thankyou = new Label("Thank You!");
        thankyou.setStyle("-fx-font-weight:bold; -fx-font-size:30; -fx-text-fill:BLACK");

        DropShadow dropShadow = new DropShadow();
        dropShadow.setColor(javafx.scene.paint.Color.BLACK); // Shadow color
        dropShadow.setOffsetX(5); // Shadow offset (right)
        dropShadow.setOffsetY(5); // Shadow offset (bottom)
        dropShadow.setRadius(10); // Shadow blur radius
        dropShadow.setSpread(0);

        Image shashiSir = new Image     ("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\ShashiSir.jpg");
        ImageView shashiSirIV = new ImageView(shashiSir);
        shashiSirIV.setFitHeight(250);
        shashiSirIV.setPreserveRatio(true);
        shashiSirIV.setStyle("-fx-background-radius: 10px; -fx-cursor: hand;");
        shashiSirIV.setEffect(dropShadow);

        Text thankyouText = new Text("We would like to express our gratitude to Shashi Sir and Core2web family for their guidance and support throughout our project. We are truly grateful for the wisdom and expertise Sir have shared with us. Once again thank you to Shashi sir and enitre Core2web family for their unwavering support and encouragement. Thankyou sir for providing us this platform to present our own ideas. It has been easier to work on our own ideas, with the practice with basic projects that Mentors conducted,  we grateful to all the mentors.");
        thankyouText.setStyle(" -fx-font-size:25; -fx-text-fill:BLACK");
        thankyouText.setWrappingWidth(700);
        thankyouText.setTextAlignment(TextAlignment.JUSTIFY);

        HBox sirPicture = new HBox(50,shashiSirIV,thankyouText);

        Label guide = new Label("Project Guide:");
        guide.setStyle("-fx-font-weight:bold; -fx-font-size:30; -fx-text-fill:BLACK");

        Image shivDada = new Image ("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\shiv.jpg");
        ImageView shivDadaIV = new ImageView(shivDada);
        shivDadaIV.setFitHeight(250);
        shivDadaIV.setPreserveRatio(true);
        shivDadaIV.setStyle("-fx-background-radius: 10px; -fx-cursor: hand;");
        shivDadaIV.setEffect(dropShadow);

        Text thankyouDada = new Text("Also We would like to express our gratitude to our project guide Shiv Dada for guiding us and helping us in tackling the errors and exceptions throughout the project. we are thankful for his consistent help and support throughout the project.");
        thankyouDada.setStyle(" -fx-font-size:25; -fx-text-fill:BLACK");
        thankyouDada.setWrappingWidth(700);
        thankyouDada.setTextAlignment(TextAlignment.JUSTIFY);

        VBox guideDetails = new VBox(20,guide,thankyouDada);
        HBox shivDadaPicture = new HBox(50,guideDetails,shivDadaIV);

        VBox thankuDetails = new VBox(40,thankyou, sirPicture, shivDadaPicture);
       
        Label founderLabel = new Label("Founder's Corner: ");
        founderLabel.setStyle("-fx-font-weight:bold; -fx-font-size:30; -fx-text-fill:BLACK");
        
        Image vishnu = new Image ("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\vishnub.jpg");
        ImageView vishnuIV = new ImageView(vishnu);
        vishnuIV.setFitHeight(250);
        vishnuIV.setPreserveRatio(true);
        vishnuIV.setStyle("-fx-background-radius: 10px; -fx-cursor: hand;");
        vishnuIV.setEffect(dropShadow);
        
        Text vishnuName = new Text(" Vishnu Shrikant Bhalerao\n Smt. Kashibai Navale College of Engineering, Vadgaon\n B.E. Computer Engineering");
        vishnuName.setStyle(" -fx-font-size:25; -fx-text-fill:BLACK");

        HBox vishnuDetails = new HBox(50,vishnuIV,vishnuName);

        Image ruchira = new Image ("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\ruchim.jpg");
        ImageView ruchiraIV = new ImageView(ruchira);
        ruchiraIV.setFitHeight(250);
        ruchiraIV.setPreserveRatio(true);
        ruchiraIV.setStyle("-fx-background-radius: 10px; -fx-cursor: hand;");
        ruchiraIV.setEffect(dropShadow);
        
        Text ruchiraName = new Text(" Ruchira Suresh Malwade\n Smt. Kashibai Navale College of Engineering, Vadgaon\n B.E. Computer Engineering");
        ruchiraName.setStyle(" -fx-font-size:25; -fx-text-fill:BLACK");

        HBox ruchiraDetails = new HBox(50,ruchiraName, ruchiraIV);

        Image shreya = new Image ("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\Shreya.jpg");
        ImageView shreyaIV = new ImageView(shreya);
        shreyaIV.setFitHeight(250);
        shreyaIV.setPreserveRatio(true);
        shreyaIV.setStyle("-fx-background-radius: 10px; -fx-cursor: hand;");
        shreyaIV.setEffect(dropShadow);
        
        Text shreyaName = new Text(" Shreya Deepak Burande\n Sinhgad College of Engineering, Pune\n B.E. Computer Engineering");
        shreyaName.setStyle(" -fx-font-size:25; -fx-text-fill:BLACK");
        HBox shreyaDetails = new HBox(50, shreyaIV, shreyaName);

        VBox founderDetails = new VBox(30,founderLabel,vishnuDetails,ruchiraDetails,shreyaDetails);

        Label copySymbol = new Label("© UrbanEase.com, Inc. or its affiliates"); 
        copySymbol.setStyle("-fx-text-fill:BLACK; -fx-font-size:20; -fx-background-color: rgba(64, 124, 119, 0.9);");
        copySymbol.setPrefWidth(1300);
        copySymbol.setPadding(new Insets(0, 0, 0, 20));
        

        VBox aboutVBox = new VBox(20, label, projectDetails, conceptsHBox,thankuDetails,founderDetails);
       // aboutVBox.setPrefSize(1300, 700);
        aboutVBox.setPadding(new Insets(50,50,50,20));

        HBox root = new HBox(10, backButton, aboutVBox);
        root.setPrefSize(1300, 700);
        root.setStyle("-fx-background-color: rgba(64, 124, 119, 0.9);");

        VBox screen = new VBox(root,copySymbol);
        ScrollPane aboutPane = new ScrollPane(screen);
        aboutPane.setPrefSize(1300, 700);
        Scene aboutScene = new Scene(aboutPane,1300,700);

        return aboutScene;
    }
}
