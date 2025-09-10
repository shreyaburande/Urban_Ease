package com.insightcoders.modules.categories;

import com.insightcoders.firebase.DataService;
import com.insightcoders.modules.HomePage;
import com.insightcoders.modules.VendorListPage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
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
import javafx.stage.Stage;

public class HomeRenovationServices {
    
    private HomePage  app;
    private DataService dataService;
    private VendorListPage vendorListPage;
    private  Scene homeRenovationServicesScene, vendorListPageScene;
    private Stage primaryStage;
    static String userName;

    public HomeRenovationServices(HomePage app, Stage primaryStage){

        this.app = app;
        this.primaryStage = primaryStage;
        dataService = new DataService();
        createHomeRenovationScene();
    }

    public void createHomeRenovationScene(){
       
        Label categories = new Label("Home Renovation");
        categories.setStyle("-fx-font-size: 60;-fx-font-weight: bold;");

        Image image1 = new Image("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\homerenovation\\paint.jpg");
        ImageView imageView1 = new ImageView(image1);
        imageView1.setFitHeight(250);
        imageView1.setPreserveRatio(true);
        imageView1.setStyle("-fx-background-radius: 30em;");

        Button button = new Button();
        button.setGraphic(imageView1);
        button.setStyle("-fx-background-color: transparent;");

        button.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Home Renovation", "Painting");
            primaryStage.setScene(vendorListPageScene);
        });

        Button name1 = new Button("Painting");
        name1.setPrefHeight( 20);
        name1.setAlignment(Pos.CENTER);
        name1.setStyle("-fx-background-color: transparent; -fx-font-size:20;");
        name1.setPadding(new Insets(0,0,0,150));
        name1.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Home Renovation", "Painting");
            primaryStage.setScene(vendorListPageScene);
        });

        VBox picture1 = new VBox(button,name1);
        picture1.setStyle("-fx-background-color: WHITE");
        picture1.setMaxWidth(300);
        picture1.setEffect(new DropShadow(10, Color.BLACK));
      
        Image image2 = new Image("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\homerenovation\\carpenter.jpeg");
        ImageView imageView2 = new ImageView(image2);
        imageView2.setFitHeight(250);
        imageView2.setPreserveRatio(true);

        Button button2 = new Button();
        button2.setGraphic(imageView2);
        button2.setStyle("-fx-background-color: transparent;");
        button2.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Home Renovation", "Carpentering");
            primaryStage.setScene(vendorListPageScene);
        });
       
        Button name2 = new Button("Carpentering");
        name2.setPrefHeight( 40);
        name2.setAlignment(Pos.CENTER);
        name2.setStyle("-fx-background-color: transparent; -fx-font-size:20;");
        name2.setPadding(new Insets(0,0,0,150));
        name2.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Home Renovation", "Carpentering");
            primaryStage.setScene(vendorListPageScene);
        });

        VBox picture2 = new VBox(button2,name2);
        picture2.setStyle("-fx-background-color: WHITE");
        picture2.setMaxWidth(100);
        picture2.setEffect(new DropShadow(10, Color.BLACK));

        Image image3 = new Image("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\homerenovation\\interior.jpg");
        ImageView imageView3 = new ImageView(image3);
        imageView3.setFitHeight(250);
        imageView3.setPreserveRatio(true);
        Button button3 = new Button();
        button3.setGraphic(imageView3);
        button3.setStyle("-fx-background-color: transparent;");
        button3.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Home Renovation", "Interier Design");
            primaryStage.setScene(vendorListPageScene);
        });

        Button name3 = new Button("Interier Design");
        name3.setPrefHeight( 20);
        name3.setAlignment(Pos.CENTER);
        name3.setStyle("-fx-background-color: transparent; -fx-font-size:20;");
        name3.setPadding(new Insets(0,0,0,150));
        name3.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Home Renovation", "Interier Design");
            primaryStage.setScene(vendorListPageScene);
        });


        VBox picture3 = new VBox(button3,name3);
        picture3.setStyle("-fx-background-color: WHITE");
        picture3.setMaxWidth(100);
        picture3.setEffect(new DropShadow(10, Color.BLACK));

        HBox pictureRow1 = new HBox(50,picture1,picture2);

        Image image4 = new Image("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\homerenovation\\fabrication.jpg");
        ImageView imageView4 = new ImageView(image4);
        imageView4.setFitHeight(250);
        imageView4.setPreserveRatio(true);
        Button button4 = new Button();
        button4.setGraphic(imageView4);
        button4.setStyle("-fx-background-color: transparent;");
        button4.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Home Renovation", "Fabrication");
            primaryStage.setScene(vendorListPageScene);
        });

        Button name4 = new Button("Fabrication");
        name4.setAlignment(Pos.CENTER);
        name4.setPrefHeight( 20);
        name4.setStyle("-fx-background-color: transparent; -fx-font-size:20;");
        name4.setPadding(new Insets(0,0,0,150));
        name4.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Home Renovation", "Fabrication");
            primaryStage.setScene(vendorListPageScene);
        });
        VBox picture4 = new VBox(button4,name4);
        picture4.setStyle("-fx-background-color: WHITE");
        picture4.setMaxWidth(100);
        picture4.setEffect(new DropShadow(10, Color.BLACK));
        
       
       
        HBox pictureRow2 = new HBox(50,picture3,picture4);

        VBox vBox = new VBox(50,categories, pictureRow1, pictureRow2);
        vBox.setAlignment(Pos.CENTER);
        vBox.setPadding(new Insets(100, 0, 20, 150));
        HBox services = new HBox(vBox);
       
        Image image = new Image("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\background.jpg");
        BackgroundImage backgroundImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT,
        BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, BackgroundSize.DEFAULT);
        Background background = new Background(backgroundImage);

        VBox vb1 = new VBox(app.navbarBox(),services);
        vb1.setBackground(background);
        vb1.setPrefSize(1300, 700);
        vb1.setStyle("-fx-background-color: rgba(64, 124, 119, 0.9);");
        // Create a ScrollPane and set its content
        ScrollPane scrollPane = new ScrollPane(vb1);
        scrollPane.setPrefHeight(700); // Set a preferred height (adjust as needed)

        homeRenovationServicesScene = new Scene(scrollPane,1300,700);
    }

    public Scene homeRenovationServiceScene(){
        return homeRenovationServicesScene;
    }

}
