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

public class ElectricServices {

    private HomePage app;
    private DataService dataService;
    private VendorListPage vendorListPage;
    private Scene electricServiceScene, vendorListPageScene;
    private Stage primaryStage;
    static String userName;

    public ElectricServices(HomePage app, Stage primaryStage) {
        this.app = app;
        this.primaryStage = primaryStage;
        dataService = new DataService();
        createElectricScene();
    }

    public void createElectricScene() {
        // Electrical Services Page
        Label categories = new Label("Electrical Services");
        categories.setStyle("-fx-font-size: 60;-fx-font-weight: bold;");
        Image image = new Image(
                "file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\background.jpg");
        BackgroundImage backgroundImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, BackgroundSize.DEFAULT);
        Background background = new Background(backgroundImage);

        Image image1 = new Image(
                "file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\ElectricServices\\ac.jpg");
        ImageView imageView1 = new ImageView(image1);
        imageView1.setFitHeight(200);
        imageView1.setPreserveRatio(true);
        // imageView1.setStyle("-fx-background-radius: 30px;");
        imageView1.setStyle("-fx-background-color: red; -fx-background-radius:20 px");

        Button button = new Button();
        button.setGraphic(imageView1);
        button.setStyle("-fx-background-color: transparent; -fx-background-radius:20px");
        button.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Electrical Services", "AC Repair & Installation");
            primaryStage.setScene(vendorListPageScene);
        });
        Button name1 = new Button(" AC Repair & Installation");
        name1.setPrefHeight(20);
        name1.setAlignment(Pos.CENTER);
        name1.setStyle("-fx-background-color: transparent; -fx-font-size:20-px;-fx-background-radius:30px;");
        name1.setPadding(new Insets(0, 0, 0, 100));
        name1.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Electrical Services", "AC Repair & Installation");
            primaryStage.setScene(vendorListPageScene);
            
        });
        button.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Electrical Services", "AC Repair & Installation");
            primaryStage.setScene(vendorListPageScene);
        });

        VBox picture1 = new VBox(button, name1);
        picture1.setStyle("-fx-background-color: WHITE; -fx-border-radius:20");
        picture1.setMaxWidth(100);
        picture1.setEffect(new DropShadow(10, Color.BLACK));

        Image image2 = new Image(
                "file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\ElectricServices\\cctv.jpg");
        ImageView imageView2 = new ImageView(image2);
        imageView2.setFitHeight(200);
        imageView2.setPreserveRatio(true);

        Button button2 = new Button();
        button2.setGraphic(imageView2);
        button2.setStyle("-fx-background-color: transparent;");
        button2.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Electrical Services", "CCTV Repair & Installation");
            primaryStage.setScene(vendorListPageScene);
        });
        Button name2 = new Button("CCTV Repair & Installation");
        name2.setPrefHeight(20);
        name2.setAlignment(Pos.CENTER);
        name2.setStyle("-fx-background-color: transparent; -fx-font-size:20;");
        name2.setPadding(new Insets(0, 0, 0, 100));
        name2.setOnAction(e -> {

            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Electrical Services", "CCTV Repair & Installation");
            primaryStage.setScene(vendorListPageScene);
        });

        VBox picture2 = new VBox(button2, name2);
        picture2.setStyle("-fx-background-color: WHITE");
        picture2.setMaxWidth(100);
        picture2.setEffect(new DropShadow(10, Color.BLACK));

        Image image3 = new Image(
                "file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\ElectricServices\\fan.jpg");
        ImageView imageView3 = new ImageView(image3);
        imageView3.setFitHeight(200);
        imageView3.setPreserveRatio(true);
        Button button3 = new Button();
        button3.setGraphic(imageView3);
        button3.setStyle("-fx-background-color: transparent;");
        button3.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Electrical Services", "Fan Repair");
            primaryStage.setScene(vendorListPageScene);
        });
        Button name3 = new Button("Fan Repair");
        name3.setPrefHeight(20);
        name3.setAlignment(Pos.CENTER);
        name3.setStyle("-fx-background-color: transparent; -fx-font-size:20;");
        name3.setPadding(new Insets(0, 0, 0, 100));
        name3.setOnAction(e -> {
                vendorListPage = new VendorListPage(this, primaryStage);
                vendorListPageScene = vendorListPage.createVendorListScene("Electrical Services", "Fan Repair");
                primaryStage.setScene(vendorListPageScene);
        });

        VBox picture3 = new VBox(button3, name3);
        picture3.setStyle("-fx-background-color: WHITE");
        picture3.setMaxWidth(100);
        picture3.setEffect(new DropShadow(10, Color.BLACK));

        HBox pictureRow1 = new HBox(20, picture1, picture2, picture3);

        Image image4 = new Image(
                "file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\ElectricServices\\fridge.jpg");
        ImageView imageView4 = new ImageView(image4);
        imageView4.setFitHeight(200);
        imageView4.setPreserveRatio(true);
        Button button4 = new Button();
        button4.setGraphic(imageView4);
        button4.setStyle("-fx-background-color: transparent;");
        button4.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Electrical Services", "Fridge Repair");
            primaryStage.setScene(vendorListPageScene);
        });
        Button name4 = new Button("Fridge Repair");
        name4.setAlignment(Pos.CENTER);
        name4.setPrefHeight(20);
        name4.setStyle("-fx-background-color: transparent; -fx-font-size:20;");
        name4.setPadding(new Insets(0, 0, 0, 100));
        name4.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Electrical Services", "Fridge Repair");
            primaryStage.setScene(vendorListPageScene);
        });
        VBox picture4 = new VBox(button4, name4);
        picture4.setStyle("-fx-background-color: WHITE");
        picture4.setMaxWidth(100);
        picture4.setEffect(new DropShadow(10, Color.BLACK));

        Image image5 = new Image(
                "file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\ElectricServices\\tv.jpg");
        ImageView imageView5 = new ImageView(image5);
        imageView5.setFitHeight(200);
        imageView5.setPreserveRatio(true);
        Button button5 = new Button();
        button5.setGraphic(imageView5);
        button5.setStyle("-fx-background-color: transparent;");
        button5.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Electrical Services", "TV Repair");
            primaryStage.setScene(vendorListPageScene);
        });

        Button name5 = new Button("TV Repair");
        name5.setAlignment(Pos.CENTER);
        name5.setPrefHeight(20);
        name5.setStyle("-fx-background-color: transparent; -fx-font-size:20;");
        name5.setPadding(new Insets(0, 0, 0, 100));
        name5.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Electrical Services", "TV Repair");
            primaryStage.setScene(vendorListPageScene);
        });

        VBox picture5 = new VBox(button5, name5);
        picture5.setStyle("-fx-background-color: WHITE");
        picture5.setMaxWidth(100);
        picture5.setEffect(new DropShadow(10, Color.BLACK));

        Image image6 = new Image(
                "file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\ElectricServices\\washing.jpg");
        ImageView imageView6 = new ImageView(image6);
        imageView6.setFitHeight(200);
        imageView6.setPreserveRatio(true);
        Button button6 = new Button();
        button6.setGraphic(imageView6);
        button6.setStyle("-fx-background-color: transparent;");
        button6.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Electrical Services", "Washing Machine Repair");
            primaryStage.setScene(vendorListPageScene);
        });

        Button name6 = new Button("Washing Machine Repair");
        name6.setAlignment(Pos.CENTER);
        name6.setPrefHeight(20);
        name6.setStyle("-fx-background-color: transparent; -fx-font-size:20;");
        name6.setPadding(new Insets(0, 0, 0, 100));
        name6.setOnAction(e -> {
            vendorListPage = new VendorListPage(this, primaryStage);
            vendorListPageScene = vendorListPage.createVendorListScene("Electrical Services", "Washing Machine Repair");
            primaryStage.setScene(vendorListPageScene);
        });

        VBox picture6 = new VBox(button6, name6);
        picture6.setStyle("-fx-background-color: WHITE");
        picture6.setMaxWidth(100);
        picture6.setEffect(new DropShadow(10, Color.BLACK));

        HBox pictureRow2 = new HBox(20, picture4, picture5, picture6);

        VBox vBox = new VBox(50, categories, pictureRow1, pictureRow2);
        vBox.setAlignment(Pos.CENTER);
        vBox.setPadding(new Insets(100, 0, 20, 50));
        HBox services = new HBox(vBox);

        VBox vb1 = new VBox(app.navbarBox(), services);
        vb1.setBackground(background);
        vb1.setPrefWidth(1300);
        vb1.setPrefHeight(700);
        vb1.setStyle("-fx-background-color: rgba(64, 124, 119, 0.9);");
        // Create a ScrollPane and set its content
        ScrollPane scrollPane = new ScrollPane(vb1);
        scrollPane.setPrefHeight(700); // Set a preferred height (adjust as needed)

        // Create the scene
        electricServiceScene = new Scene(scrollPane, 1300, 700);
    }

    public Scene electricServiceScene() {
        return electricServiceScene;
    }
}
