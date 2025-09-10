package com.insightcoders.modules;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import java.util.List;

import com.insightcoders.controller.LoginController;
import com.insightcoders.controller.VendorListController;
import com.insightcoders.firebase.DataService;
import com.insightcoders.modules.categories.CleaningServices;
import com.insightcoders.modules.categories.ElectricServices;
import com.insightcoders.modules.categories.Gardening;
import com.insightcoders.modules.categories.HomeRenovationServices;
import com.insightcoders.modules.categories.PestControl;
import com.insightcoders.modules.categories.PlumbingServices;
import com.insightcoders.modules.categories.VendorList;

public class VendorListPage{
    private VendorListController vendorListController = new VendorListController();
    private DataService dataService;
    private Scene vendorListScene;
    private Stage primaryStage;
    private HomePage homePage;
    private LoginController loginController;
    VBox vendorListVBox;
    ScrollPane scrollPane;
    static String userName;
    private int rating = 0;
    private Label ratingLabel;

    public VendorListPage(ElectricServices electricServices, Stage primaryStage){
        this.primaryStage = primaryStage;
        dataService = new DataService();
    }

    public VendorListPage(CleaningServices cleaningServices, Stage primaryStage){
        this.primaryStage = primaryStage;
        dataService = new DataService();
    }

    public VendorListPage(Gardening gardening, Stage primaryStage){
        this.primaryStage = primaryStage;
        dataService = new DataService();
    }

    public VendorListPage(HomeRenovationServices homeRenovationServices, Stage primaryStage){
        this.primaryStage = primaryStage;
        dataService = new DataService();
    }

    public VendorListPage(PestControl pestControl, Stage primaryStage){
        this.primaryStage = primaryStage;
        dataService = new DataService();
    }

    public VendorListPage(PlumbingServices plumbingServices, Stage primaryStage){
        this.primaryStage = primaryStage;
        dataService = new DataService();
    }

    public VendorListPage(HomePage homePage, Stage primaryStage) {
        this.homePage = homePage;
        this.primaryStage = primaryStage;
        dataService = new DataService();
    }

    public Scene createVendorListScene(String categories,String workType) {
        homePage = new HomePage(loginController, primaryStage);
        Image backArrow = new Image("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\backArrow.png");
        ImageView backArrowIView = new ImageView(backArrow);

        Button backButton = new Button();
        backButton.setGraphic(backArrowIView);
        backButton.setStyle("-fx-background-color:rgba(45, 94, 89, 0.9); -fx-background-radius: 40px;-fx-border-radius:30px");
        backButton.setTextFill(Color.BLACK);
        backButton.setPrefSize(30,30);
        backButton.setFont(new Font(20));
        backButton.setOnAction(e ->{
            if(categories == "Electrical Services"){
                homePage.navigateToElectricServices();
            }else if (categories == "Cleaning"){
                homePage.navigateToCleaningServices();
            }else if (categories == "Gardening Services"){
                homePage.navigateToGardening();
            }else if (categories == "Home Renovation"){
                homePage.navigateToHomeRenovationServices();
            }else if (categories == "Pest Control Services"){
                homePage.navigateToPestControl();
            }else if (categories == "Plumbing Services"){
                homePage.navigateToPlumbingServices();
            }else{
                loginController = new LoginController(primaryStage);
                loginController.navigateToHomePage();
            }
        });
        VBox backVBox = new VBox(backButton);
        backVBox.setLayoutY(100);

        VBox vendorListCard = new VBox(30);
        vendorListCard.setPrefWidth(1000);
        vendorListCard.setPadding(new Insets(50,100,500,100));
        vendorListCard.setStyle("-fx-background-color:Transparent");

        List<VendorList> vendorListByWork = vendorListController.getVendors(workType);

        if(vendorListByWork.isEmpty()){
            Image emptyPageImage = new Image("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\wfh-work.gif");
            ImageView emptyImageView = new ImageView(emptyPageImage);
            emptyImageView.prefWidth(100);
            Label emptyLabel = new Label("No Vendors Available!...\nVisit Again ThankYou!...");
            emptyLabel.setFont(Font.font("Elephant", 30));
            VBox emptyVBox = new VBox(10, emptyLabel, emptyImageView);
            emptyVBox.setPadding(new Insets(50));
            HBox emptyPage = new HBox(250, backVBox, emptyVBox);
            emptyPage.setPrefSize(1300, 700);
            emptyPage.setStyle("-fx-background-color:rgba(64, 124, 119, 0.9)");
            scrollPane = new ScrollPane(emptyPage);
            try{
                throw new UrbanEaseException("No Vendors Available!...");
            }catch(UrbanEaseException ue){
                System.out.println(ue.getMessage());
            }      
        }else{
            for (VendorList vendor : vendorListByWork) {
                    vendorListCard.getChildren().add(createVendorCard(vendor));
            }
            HBox vendorListPage = new HBox(40, backVBox, vendorListCard); 
            vendorListPage.setPrefSize(1300, 700);
            vendorListPage.setStyle("-fx-background-color:rgba(64, 124, 119, 0.9)");
            scrollPane = new ScrollPane(vendorListPage);
        }
        scrollPane.setPrefSize(1300,650);
        scrollPane.setStyle("-fx-background-color:rgba(64, 124, 119, 0.9)");
        vendorListScene = new Scene(scrollPane, 1300, 700);
        return vendorListScene;
    }

    public Scene createVendorListScene(String categories) {
       
        homePage = new HomePage(loginController, primaryStage);
        Image backArrow = new Image("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\backArrow.png");
        ImageView backArrowIView = new ImageView(backArrow);

        Button backButton = new Button();
        backButton.setGraphic(backArrowIView);
        backButton.setStyle("-fx-background-color:rgba(45, 94, 89, 0.9); -fx-background-radius: 40px;-fx-border-radius:30px");
        backButton.setTextFill(Color.BLACK);
        backButton.setPrefSize(30,30);
        backButton.setFont(new Font(20));
        backButton.setOnAction(e ->{
            if(categories == "Electrical Services"){
                homePage.navigateToElectricServices();
            }else if (categories == "Cleaning"){
                homePage.navigateToCleaningServices();
            }else if (categories == "Gardening Services"){
                homePage.navigateToGardening();
            }else if (categories == "Home Renovation"){
                homePage.navigateToHomeRenovationServices();
            }else if (categories == "Pest Control Services"){
                homePage.navigateToPestControl();
            }else if (categories == "Plumbing Services"){
                homePage.navigateToPlumbingServices();
            }else{
                loginController = new LoginController(primaryStage);
                loginController.navigateToHomePage();
            }
        });
        VBox backVBox = new VBox(backButton);
        backVBox.setLayoutY(100);

        VBox vendorListCard = new VBox(30);
        vendorListCard.setPrefWidth(1000);
        vendorListCard.setPadding(new Insets(50,100,500,100));
        vendorListCard.setStyle("-fx-background-color:Transparent");

        List<VendorList> vendorList = vendorListController.getVendors();

        if(vendorList.isEmpty()){
            Image emptyPageImage = new Image("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\wfh-work.gif");
            ImageView emptyImageView = new ImageView(emptyPageImage);
            emptyImageView.prefWidth(100);
            Label emptyLabel = new Label("No Vendors Available!...\nVisit Again ThankYou!...");
            emptyLabel.setFont(Font.font("Elephant", 30));
            VBox emptyVBox = new VBox(10, emptyLabel, emptyImageView);
            emptyVBox.setPadding(new Insets(50));
            HBox emptyPage = new HBox(250, backVBox, emptyVBox);
            emptyPage.setPrefSize(1300, 700);
            emptyPage.setStyle("-fx-background-color:rgba(64, 124, 119, 0.9)");
            scrollPane = new ScrollPane(emptyPage);
            try{
                throw new UrbanEaseException("No Vendors Available!...");
            }catch(UrbanEaseException ue){
                System.out.println(ue.getMessage());
            }
        }else{
            for(VendorList vendor : vendorList){
                vendorListCard.getChildren().add(createVendorCard(vendor));
            }
            HBox vendorListPage = new HBox(40, backVBox, vendorListCard); 
            vendorListPage.setPrefSize(1300, 700);
            vendorListPage.setStyle("-fx-background-color:rgba(64, 124, 119, 0.9)");
            scrollPane = new ScrollPane(vendorListPage);
        }
        scrollPane.setPrefSize(1300,650);
        scrollPane.setStyle("-fx-background-color:rgba(64, 124, 119, 0.9)");
        vendorListScene = new Scene(scrollPane, 1300, 700);
        return vendorListScene;
    }

    HBox createVendorCard(VendorList vendor) {
        // Create and style player image

        Image imageUrl = new Image(vendor.getImageUrl());
       // vendorImage.preserveRatioProperty(true);
        ImageView vendorImageView = new ImageView(imageUrl);
        vendorImageView.setFitHeight(150);
        vendorImageView.setFitWidth(100);
        vendorImageView.setPreserveRatio(true);
        vendorImageView.setStyle("-fx-border-color: black; -fx-border-width: 1px;-fx-border-style: solid;");

        // Create name label
        Label firstName = new Label(vendor.getFirstName());
        firstName.setStyle("-fx-font-size : 20px;-fx-font-weight: bold;");
        Label lastName = new Label(vendor.getLastName());
        lastName.setStyle("-fx-font-size : 20px;-fx-font-weight: bold;");
        HBox vendorNameHBox = new HBox(10, firstName, lastName);

        // Create work label
        Label workLabel = new Label("Work : ");
        workLabel.setStyle("-fx-font-size : 20px;-fx-font-weight: bold;");
        Label work = new Label(String.valueOf(vendor.getWork()));
        work.setStyle("-fx-font-size : 20px;-fx-font-weight:bold;");
        HBox workHBox = new HBox(workLabel, work);

        // // Create city label
        Label cityLabel = new Label("City : ");
        cityLabel.setStyle("-fx-font-size : 20px;-fx-font-weight:bold;");

        Label city = new Label(vendor.getCity());
        city.setStyle("-fx-font-size : 20px;-fx-font-weight:bold;");
        HBox cityHBox = new HBox(cityLabel, city);

        Button bookButton = new Button("Book Service");
        bookButton.setFont(new Font(20));
        bookButton.setStyle("-fx-background-color: rgba(45, 94, 89, 0.9); -fx-font-size : 20px;-fx-text-fill:BLACK; -fx-font-weight:bold;");
        bookButton.setOnAction(e ->{
            LoginController.infoBox("Service Booked Successfully!",null,null);
            bookButton.setText("Cancel");
            if(bookButton.getText() == "Cancel"){
                bookButton.setOnAction(event ->{
                    LoginController.infoBox("Service Cancelled!",null,null);
                    bookButton.setText("Book Service");
                });
            }else{
                bookButton.setOnAction(event ->{
                    LoginController.infoBox("Service Booked Successfully!",null,null);
                    bookButton.setText("Cancel");
                });
            }
        });

        HBox stars = createStarRating();
        ratingLabel = new Label("Rating: "+ rating);

        stars.setOnMouseClicked(e ->{
            int clickedStar = (int) ((e.getX() / 20)+1);
            rating = clickedStar;
            ratingLabel.setText("Rating: " + rating);
        });

        HBox ratingBox = new HBox(10, stars, ratingLabel);

        // VBox to hold vendor information
        VBox vendorCardVBox = new VBox(10, vendorNameHBox, workHBox, cityHBox, bookButton, ratingBox);
        // HBox to hold entire player card
        HBox vendorCardHBox = new HBox(30, vendorImageView, vendorCardVBox);
        vendorCardHBox.setPadding(new Insets(20,0,0, 20));
        vendorCardHBox.setStyle("-fx-background-color: rgba(255, 255, 255, 0.5);-fx-background-radius: 30px; -fx-border-color: black; -fx-border-width: 2px;-fx-border-style: solid; -fx-border-radius:30px;");
       // vendorCardHBox.setStyle("-fx-border-color: black; -fx-border-width: 2px;-fx-border-style: solid; -fx-border-radius:10px; -fx-background-color: WHITE;");
        vendorCardHBox.setPrefWidth(500);
        return vendorCardHBox;
    }

    private HBox createStarRating(){
        HBox stars = new HBox(5);
        stars.setStyle("-fx-font-size: 20px; -fx-font-weight: bold");

        for(int i=0; i<=4; i++){
            Label star = new Label("★");
            stars.setId(String.valueOf(i));
            stars.getChildren().add(star);
        }
        return stars;
    }
}

class UrbanEaseException extends Exception{
    UrbanEaseException(String str){
        super(str);
    }
}
