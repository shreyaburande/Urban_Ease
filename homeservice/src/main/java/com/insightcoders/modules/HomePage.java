package com.insightcoders.modules;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.firebase.cloud.StorageClient;
import com.insightcoders.controller.LoginController;
import com.insightcoders.firebase.DataService;
import com.insightcoders.modules.categories.CleaningServices;
import com.insightcoders.modules.categories.ElectricServices;
import com.insightcoders.modules.categories.Gardening;
import com.insightcoders.modules.categories.HomeRenovationServices;
import com.insightcoders.modules.categories.PestControl;
import com.insightcoders.modules.categories.PlumbingServices;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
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
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;

public class HomePage{

    private Stage primaryStage;
    private Scene electricServicesScene, homeRenovationServicesScene, cleaningServicesScene, plumbingServicesScene,pestControlScene, gardeningScene;

    private LoginController loginController;
    private ElectricServices electricServices;
    private HomeRenovationServices homeRenovationServices;
    private CleaningServices cleaningServices;
    private PlumbingServices plumbingServices;
    private PestControl pestControl;
    private Gardening gardening;
    private VendorListPage vendorListPage;
    private AboutUs aboutUs;

    static String userName;
    private DataService dataService = new DataService();
    private Scene homePageScene, loginScene, vendorListPageScene, aboutUsScene;
    private Label userProfileName;
    VBox vb;
    ScrollPane scrollPane = new ScrollPane();

    public HomePage(LoginController loginController, Stage primaryStage) {
        this.loginController = loginController;
        this.primaryStage = primaryStage;
        createUserScene();
    }
    

    // public HomePage(){
        
    // }

    public HBox navbarBox(){
        // Navbar
        Image img = new Image(
            "file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\logo.jpg");
        ImageView iv = new ImageView(img);
        iv.setPreserveRatio(true);
        iv.setFitHeight(70);
        Label companyLabel = new Label("𝙐𝙧𝙗𝙖𝙣 𝙀𝙖𝙨𝙚");
        companyLabel.setFont(new Font(20));
        companyLabel.setPadding(new Insets(20, 0, 0, 0));
        companyLabel.setTextFill(Color.GOLDENROD);

        HBox logo = new HBox(iv, companyLabel);

        Button home = new Button("Home");
        home.setStyle("-fx-background-color: transparent; -fx-font-size: 16pt; -fx-font-weight:bold;");
        home.hoverProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {

                home.setUnderline(true);
                home.setCursor(Cursor.HAND);

            } else {

                home.setUnderline(false);
            }
        });

        home.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                loginController = new LoginController(primaryStage);
                loginController.navigateToHomePage(); 
            }
        });

        Button discover = new Button("Discover");
        discover.setStyle("-fx-background-color: transparent; -fx-font-size: 16pt; -fx-font-weight:bold;");
        discover.setOnAction(e -> scrollToCategories(scrollPane));
        discover.hoverProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {

                discover.setUnderline(true);
                discover.setCursor(Cursor.HAND);

            } else {

                discover.setUnderline(false);
            }
        });

        Button about = new Button("About Us");
        about.setStyle("-fx-background-color: transparent; -fx-font-size: 16pt; -fx-font-weight:bold;");
        about.setOnAction(e -> {
            aboutUs = new AboutUs(this, primaryStage);
            aboutUsScene = aboutUs.CreateAboutUsScene();
            primaryStage.setScene(aboutUsScene);
        });
        about.hoverProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {

                about.setUnderline(true);
                about.setCursor(Cursor.HAND);

            } else {

                about.setUnderline(false);
            }
        });

        HBox buttons = new HBox(10, home, discover, about);
        buttons.setPadding(new Insets(20, 0, 0, 0));

        userProfileName = new Label();
        userProfileName.setStyle("-fx-font-size: 16pt; -fx-font-weight:bold;");
        try {
            String key = LoginController.key; // get the username key from logincontroller
            System.out.println("Value of key: " + key);

            DocumentSnapshot dataObject = dataService.getData("users", key); // get user data From firestore

            userName = dataObject.getString("firstname"); // fetch the username from dataoject
            System.out.println("username fetched: " + userName);

            userProfileName.setText("Welcome " + userName + " ! "); // set the username in the label

        } catch (Exception e) {
            e.printStackTrace();
        }

        Image imgProfile = new Image(
                "file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\userProfile.png");
        ImageView ivProfile = new ImageView(imgProfile);
        ivProfile.setFitHeight(50);
        ivProfile.setPreserveRatio(true);

        Button profileButton = new Button();
        profileButton.setGraphic(ivProfile);
        profileButton.setStyle("-fx-background-color: transparent;");

        profileButton.hoverProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {

                profileButton.setCursor(Cursor.HAND);

            } else {

            }
        });

        profileButton.setOnAction(event -> showProfileDialog(primaryStage));

        HBox profileDetails = new HBox(10, userProfileName, profileButton);
        profileDetails.setPadding(new Insets(0, 0, 0, 450));
        profileDetails.setAlignment(Pos.CENTER_RIGHT);
        HBox navbar = new HBox(10,logo, buttons, profileDetails);
        navbar.setPrefHeight(80);
        navbar.setStyle("-fx-background-color: WHITE;-fx-border-color: black; -fx-border-width: 0 0 0.5 0;");
        return navbar;
    }
    public void createUserScene() {
        // Home page

        DropShadow dropShadow = new DropShadow();
        dropShadow.setColor(javafx.scene.paint.Color.BLACK); // Shadow color
        dropShadow.setOffsetX(5); // Shadow offset (right)
        dropShadow.setOffsetY(5); // Shadow offset (bottom)
        dropShadow.setRadius(10); // Shadow blur radius
        dropShadow.setSpread(0); // No spread

        DropShadow dropShadowEntered = new DropShadow();
        dropShadowEntered.setColor(Color.BLACK);
        dropShadowEntered.setRadius(10);
        dropShadowEntered.setSpread(0.5); 

        Label companyLabel1 = new Label("𝙐𝙧𝙗𝙖𝙣 𝙀𝙖𝙨𝙚");
        companyLabel1.setTextFill(Color.GOLDENROD);
        // companyLabel.setFont(new Font(100));
        companyLabel1.setFont(Font.font("Arial", 50));
        companyLabel1.setPadding(new Insets(50,0,0,300));
        Label moto = new Label("Relax, We've Got This: \nA friendly, approachable tone that promises support...");
        moto.setFont(Font.font("Zefani", 30));
        moto.setPadding(new Insets(0,0,0,300));
        moto.setTextFill(Color.WHITE);

        VBox companyVBox = new VBox(10, companyLabel1, moto);

        TextField searchBar = new TextField();
        searchBar.setPrefSize(400, 60);
        searchBar.setStyle("-fx-background-radius: 30 0  0 30;-fx-font-size:20; -fx-background-color: WHITE;");
        searchBar.setPadding(new Insets(0, 0, 0, 100));
        searchBar.setPromptText("");

        final String placeholderText = "What services do you need...";
        final IntegerProperty counter = new SimpleIntegerProperty(0);

        // Create a timeline for the animation
        Timeline typewriterAnimation = new Timeline(
                new KeyFrame(Duration.seconds(0.1), event -> {
                    if (counter.get() <= placeholderText.length()) {
                        searchBar.setPromptText(placeholderText.substring(0, counter.get()));
                        counter.set(counter.get() + 1);
                    } else {
                        counter.set(0); // Reset the counter for continuous typing
                    }
                }));
        typewriterAnimation.setCycleCount(Animation.INDEFINITE);
        typewriterAnimation.play();

        ComboBox<String> comboBox = new ComboBox<>();
        comboBox.setPrefSize(400, 60);
        comboBox.getItems().addAll("Electric Work", "Plumbing", "Home Renovation","Pest Control","Gardening","Cleaning");

        comboBox.setOnAction(e -> {
            String selectedValue = comboBox.getSelectionModel().getSelectedItem();
            System.out.println("Selected: " + selectedValue);

            if(selectedValue == "Electric Work"){
                navigateToElectricServices();
            } else if(selectedValue == "Plumbing"){
                navigateToPlumbingServices();
            } else if(selectedValue == "Home Renovation"){
                navigateToHomeRenovationServices();
            } else if(selectedValue == "Pest Control"){
                navigateToPestControl();
            } else if(selectedValue == "Gardening"){
                navigateToGardening();
            } else if(selectedValue == "Cleaning"){
                navigateToCleaningServices();
            }
            
        });

        comboBox.setStyle(" -fx-background-color: WHITE;");

        searchBar.setOnMouseClicked(event -> {
            
        });

        Button search = new Button("🔍");
        search.setPrefSize(100, 60);
        search.setStyle("-fx-background-radius: 0 30 30 0 ;-fx-font-size:35; -fx-background-color: WHITE;");
        search.setPadding(new Insets(0, 0, 0, 8));
        search.setOnMouseEntered(event -> search.setCursor(Cursor.HAND));
        
        search.setOnAction(e -> {
            if(searchBar.getText().isEmpty()){
                vendorListPage = new VendorListPage(this, primaryStage);
                vendorListPageScene = vendorListPage.createVendorListScene("vendors");
                primaryStage.setScene(vendorListPageScene);
            }else{
                String searchText = searchBar.getText();
                System.out.println("Searching for: " + searchText);
            }
        });

        HBox searchBar_Container = new HBox(searchBar,comboBox, search);
        searchBar_Container.setPadding(new Insets(100, 0, 0, 200));

        HBox root = new HBox(searchBar_Container);

        Label categories = new Label("Categories");
        categories.setStyle("-fx-font-size: 60;-fx-font-weight: bold;");

        Image image1 = new Image(
                "file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\homePageServices\\electrician.jpg");
        ImageView imageView1 = new ImageView(image1);
        imageView1.setFitHeight(200);
        imageView1.setPreserveRatio(true);

        Button button = new Button();
        button.setGraphic(imageView1);
        button.setStyle("-fx-background-color: transparent;");
        button.setOnAction(e -> {

            navigateToElectricServices();

        });

        Button name1 = new Button("Electric Work");
        name1.setPrefHeight(20);
        name1.setStyle("-fx-background-color: transparent; -fx-font-size:25;");
        name1.setPadding(new Insets(0, 0, 0, 100));
        name1.setOnAction(e -> {
            navigateToElectricServices();

        });

        VBox picture1 = new VBox(button, name1);
        picture1.setStyle("-fx-background-color: white;" +
                "-fx-background-radius: 10px");
        picture1.setMaxWidth(100);
        picture1.setEffect(dropShadow);

        picture1.setOnMouseEntered(e -> picture1.setEffect(dropShadowEntered));
        picture1.setOnMouseExited(e -> picture1.setEffect(dropShadow));

        Image image2 = new Image(
                "file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\homePageServices\\plumbing.jpg");
        ImageView imageView2 = new ImageView(image2);
        imageView2.setFitHeight(200);
        imageView2.setPreserveRatio(true);

        Button button2 = new Button();
        button2.setGraphic(imageView2);
        button2.setStyle("-fx-background-color: transparent;");
        button2.setOnAction(e -> {

            navigateToPlumbingServices();
        });

        Button name2 = new Button("Plumbing");
        name2.setPrefHeight(40);
        name2.setStyle("-fx-background-color: transparent; -fx-font-size:25;");
        name2.setPadding(new Insets(0, 0, 0, 100));
        name2.setOnAction(e -> {

            navigateToPlumbingServices();
        });

        VBox picture2 = new VBox(button2, name2);
        picture2.setMaxWidth(100);
        picture2.setStyle("-fx-background-color: white;" +
                "-fx-background-radius: 10px");
        picture2.setEffect(dropShadow);
        picture2.setOnMouseEntered(e -> picture2.setEffect(dropShadowEntered));
        picture2.setOnMouseExited(e -> picture2.setEffect(dropShadow));

        Image image3 = new Image(
                "file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\homePageServices\\carpenter.jpg");
        ImageView imageView3 = new ImageView(image3);

        imageView3.setFitHeight(200);
        imageView3.setPreserveRatio(true);
        Button button3 = new Button();
        button3.setGraphic(imageView3);
        button3.setStyle("-fx-background-color: transparent;");
        button3.setOnAction(e -> {

            navigateToHomeRenovationServices();
        });

        Button name3 = new Button("Home Renovation");
        name3.setPrefHeight(20);
        name3.setStyle("-fx-background-color: transparent; -fx-font-size:25;");
        name3.setPadding(new Insets(0, 0, 0, 100));
        name3.setOnAction(e -> {

            navigateToHomeRenovationServices();
        });

        VBox picture3 = new VBox(button3, name3);
        picture3.setStyle("-fx-background-color: white;" +
                "-fx-background-radius: 10px");
        picture3.setMaxWidth(100);
        picture3.setEffect(dropShadow);

        picture3.setOnMouseEntered(e -> picture3.setEffect(dropShadowEntered));
        picture3.setOnMouseExited(e -> picture3.setEffect(dropShadow));

        HBox pictureRow1 = new HBox(20, picture1, picture2, picture3);

        Image image4 = new Image(
                "file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\homePageServices\\pastecontrol.jpg");
        ImageView imageView4 = new ImageView(image4);
        imageView4.setFitHeight(200);
        imageView4.setPreserveRatio(true);
        Button button4 = new Button();
        button4.setGraphic(imageView4);
        button4.setStyle("-fx-background-color: transparent;");
        button4.setOnAction(e -> {

            navigateToPestControl();
        });

        Button name4 = new Button("Pest Control");
        name4.setPrefHeight(20);
        name4.setStyle("-fx-background-color: transparent; -fx-font-size:25;");
        name4.setPadding(new Insets(0, 0, 0, 100));
        name4.setOnAction(e -> {

            navigateToPestControl();
        });
        VBox picture4 = new VBox(button4, name4);
        picture4.setStyle("-fx-background-color: white;" +
                "-fx-background-radius: 10px");
        picture4.setMaxWidth(100);
        picture4.setEffect(dropShadow);

        picture4.setOnMouseEntered(e -> picture4.setEffect(dropShadowEntered));
        picture4.setOnMouseExited(e -> picture4.setEffect(dropShadow));

        Image image5 = new Image(
                "file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\homePageServices\\gardening.jpg");
        ImageView imageView5 = new ImageView(image5);
        imageView5.setFitHeight(200);
        imageView5.setPreserveRatio(true);
        Button button5 = new Button();
        button5.setGraphic(imageView5);
        button5.setStyle("-fx-background-color: transparent;");
        button5.setOnAction(e -> {

            navigateToGardening();
        });

        Button name5 = new Button("Gardning");
        name5.setPrefHeight(20);
        name5.setStyle("-fx-background-color: transparent; -fx-font-size:25;");
        name5.setPadding(new Insets(0, 0, 0, 100));
        name5.setOnAction(e -> {

            navigateToGardening();
        });

        VBox picture5 = new VBox(button5, name5);
        picture5.setStyle("-fx-background-color: white;" +
                "-fx-background-radius: 10px");
        picture5.setMaxWidth(100);
        picture5.setEffect(dropShadow);
        picture5.setOnMouseEntered(e -> picture5.setEffect(dropShadowEntered));
        picture5.setOnMouseExited(e -> picture5.setEffect(dropShadow));

        Image image6 = new Image(
                "file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\homePageServices\\cleaning.jpg");
        ImageView imageView6 = new ImageView(image6);
        imageView6.setFitHeight(200);
        imageView6.setPreserveRatio(true);
        Button button6 = new Button();
        button6.setGraphic(imageView6);
        button6.setStyle("-fx-background-color: transparent;");
        button6.setOnAction(e -> {

            navigateToCleaningServices();
        });

        Button name6 = new Button("Cleaning");
        name6.setPrefHeight(20);
        name6.setStyle("-fx-background-color: transparent; -fx-font-size:25;");
        name6.setPadding(new Insets(0, 0, 0, 100));
        name6.setOnAction(e -> {

            navigateToCleaningServices();
        });

        VBox picture6 = new VBox(button6, name6);
        picture6.setStyle("-fx-background-color: white;" +
                "-fx-background-radius: 10px");
        picture6.setMaxWidth(100);
        picture6.setEffect(dropShadow);
        picture6.setOnMouseEntered(e -> picture6.setEffect(dropShadowEntered));
        picture6.setOnMouseExited(e -> picture6.setEffect(dropShadow));

        HBox pictureRow2 = new HBox(20, picture4, picture5, picture6);

        VBox vBox = new VBox(30, categories, pictureRow1, pictureRow2);
        vBox.setAlignment(Pos.CENTER);
        vBox.setPadding(new Insets(50, 0, 50, 50));
        HBox services = new HBox(vBox);

        // About
        Label companyLabel = new Label("Urban Ease");
        companyLabel.setStyle("-fx-font-size:20;-fx-text-fill:WHITE;-fx-font-weight:bold");
        Text companyText = new Text("About Us \nWhat we Provide \nHow we do it \nTerms & Conditions");
        companyText.setFont(new Font(15));
        companyText.setFill(Color.WHITE);
        VBox companyBox = new VBox(20, companyLabel, companyText);
        Label usersLabel = new Label("Users");
        usersLabel.setStyle("-fx-font-size:20;-fx-text-fill:WHITE;-fx-font-weight:bold");
        Text usersText = new Text("Join as User \nCategories \nlocation \nreviews");
        usersText.setFont(new Font(15));
        usersText.setFill(Color.WHITE);
        VBox usersBox = new VBox(20, usersLabel, usersText);
        Label vendorsLabel = new Label("Vendors");
        vendorsLabel.setStyle("-fx-font-size:20;-fx-text-fill:WHITE;-fx-font-weight:bold");
        Text vendorsText = new Text("Join as Vendor \nworking categories \nContact us \nreviews");
        vendorsText.setFont(new Font(15));
        vendorsText.setFill(Color.WHITE);
        VBox vendorsBox = new VBox(20, vendorsLabel, vendorsText);

        Label contactLabel = new Label("Contact us");
        contactLabel.setStyle("-fx-font-size:20;-fx-text-fill:WHITE;-fx-font-weight:bold");
        Text contactText = new Text(
                "3rd Floor, Walhekar Properties,\nabove HDFC Bank, Narhe, Pune - 411041 \nemail: urban_ease@gmail.com\ncontact no.: +91 9130223520");
        contactText.setFont(new Font(15));
        contactText.setFill(Color.WHITE);
        VBox contactBox = new VBox(20, contactLabel, contactText);

        Label followLabel = new Label("Follow us");
        followLabel.setStyle("-fx-font-size:20;-fx-text-fill:WHITE; -fx-font-weight:bold");
          
        Image facebookIcon = new Image("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\socialMediaIcons\\facebook.png");
        ImageView icon1 = new ImageView(facebookIcon);
        icon1.setPreserveRatio(true);
        icon1.setFitHeight(40);
        
        Image linkedinIcon = new Image(
            "file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\socialMediaIcons\\linkedin.png");
        ImageView icon2 = new ImageView(linkedinIcon);
        icon2.setPreserveRatio(true);
        icon2.setFitHeight(40);

        Image instagramIcon = new Image("file:javafx/homeservice/src/main/java/com/insightcoders/assets/images/socialMediaIcons/instagram.png");
        ImageView icon3 = new ImageView(instagramIcon);
        icon3.setPreserveRatio(true);
        icon3.setFitHeight(40);
        
        Image twitterIcon = new Image("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\socialMediaIcons\\twitter.png");
        ImageView icon4 = new ImageView(twitterIcon);
        icon4.setPreserveRatio(true);
        icon4.setFitHeight(40);
        
        HBox followHBox = new HBox( 10, icon1, icon2, icon3, icon4);
        VBox followVBox = new VBox(20, followLabel, followHBox);

        HBox aboutHBox = new HBox(60, companyBox, usersBox, vendorsBox, contactBox, followVBox);
        aboutHBox.setAlignment(Pos.CENTER);
        VBox aboutVBox = new VBox(aboutHBox);
        aboutVBox.setPadding(new Insets(30, 5, 70, 5));
        aboutVBox.setAlignment(Pos.CENTER);
        aboutVBox.setStyle("-fx-background-color: rgba(5, 7, 7, 0.9);");

        // home-page
        VBox vb1 = new VBox(10, navbarBox(), companyVBox, root, services, aboutVBox);
        vb1.setPrefWidth(1290);
        vb1.setStyle("-fx-background-color: rgba(64, 124, 119, 0.9);");
        // Create a ScrollPane and set its content
        scrollPane = new ScrollPane(vb1);
        scrollPane.setPrefHeight(700); // Set a preferred height (adjust as needed)
        homePageScene = new Scene(scrollPane, 1290, 700);

    }

    private void scrollToCategories(ScrollPane scrollPane) {
        scrollPane.setVvalue(0.7); // Scroll to the bottom
    }
    
    public void handlelogout(){
        loginController = new LoginController(primaryStage);
        loginScene = loginController.loginScene();
        primaryStage.setScene(loginScene);
    }

    public void navigateToElectricServices() {
        electricServices = new ElectricServices(this, primaryStage);
        electricServicesScene = electricServices.electricServiceScene();
        primaryStage.setScene(electricServicesScene);
    }

    public void navigateToHomeRenovationServices() {
        homeRenovationServices = new HomeRenovationServices(this, primaryStage);
        homeRenovationServicesScene = homeRenovationServices.homeRenovationServiceScene();
        primaryStage.setScene(homeRenovationServicesScene);
    }

    public void navigateToCleaningServices() {
        cleaningServices = new CleaningServices(this, primaryStage);
        cleaningServicesScene = cleaningServices.cleaningServicesScene();
        primaryStage.setScene(cleaningServicesScene);
    }

    public void navigateToPlumbingServices() {
        plumbingServices = new PlumbingServices(this, primaryStage);
        plumbingServicesScene = plumbingServices.plumbingServicesScene();
        primaryStage.setScene(plumbingServicesScene);
    }

    public void navigateToPestControl() {
        pestControl = new PestControl(this, primaryStage);
        pestControlScene = pestControl.pestControlScene();
        primaryStage.setScene(pestControlScene);
    }

    public void navigateToGardening() {
        gardening = new Gardening(this, primaryStage);
        gardeningScene = gardening.gardeningScene();
        primaryStage.setScene(gardeningScene);
    }

    public void showProfileDialog(Stage ownerStage) {
        Stage popupStage = new Stage();
        
        // Create buttons for Logout, Settings, and Edit Profile
        Button editProfileButton = new Button("Edit Profile");
        editProfileButton.setStyle("-fx-background-color: transparent; -fx-font-size:20;-fx-background-width:100;-fx-font-weight:bold");
        editProfileButton.setOnMouseEntered(event -> {
            editProfileButton.setStyle("-fx-background-color: transparent; -fx-font-size:20;-fx-background-width:100;-fx-font-weight:bold; -fx-text-fill: rgba(25, 123, 94, 0.97);");
            editProfileButton.setCursor(Cursor.HAND);
        });
        editProfileButton.setOnMouseExited(event -> editProfileButton.setStyle("-fx-background-color: transparent; -fx-font-size:20;-fx-background-width:100;-fx-font-weight:bold;"));

        Button settingsButton = new Button("Settings");
        settingsButton.setStyle("-fx-background-color: transparent;-fx-font-size:20;-fx-background-width:100;-fx-font-weight:bold");
        settingsButton.setOnMouseEntered(event -> {
            settingsButton.setStyle("-fx-background-color: transparent; -fx-font-size:20;-fx-background-width:100;-fx-font-weight:bold; -fx-text-fill: rgba(25, 123, 94, 0.97);");
            settingsButton.setCursor(Cursor.HAND);
        });
        settingsButton.setOnMouseExited(event -> settingsButton.setStyle("-fx-background-color: transparent; -fx-font-size:20;-fx-background-width:100;-fx-font-weight:bold;"));

        Button logoutButton = new Button("Logout");
        logoutButton.setStyle("-fx-background-color: transparent; -fx-font-size:20;-fx-background-width:100;-fx-font-weight:bold ");
        logoutButton.setOnMouseEntered(event -> {
            logoutButton.setStyle("-fx-background-color: transparent; -fx-font-size:20;-fx-background-width:100;-fx-font-weight:bold; -fx-text-fill: rgba(25, 123, 94, 0.97);");
            logoutButton.setCursor(Cursor.HAND);
        });
        logoutButton.setOnMouseExited(event -> logoutButton.setStyle("-fx-background-color: transparent; -fx-font-size:20;-fx-background-width:100;-fx-font-weight:bold;"));

        // Handle button actions (you can add your logic here)
        logoutButton.setOnAction(e -> {
            handlelogout();
            popupStage.close();
        });
        settingsButton.setOnAction(e -> {
            popupStage.close();
        });
        editProfileButton.setOnAction(e -> {
            popupStage.close();
        });

        // // Arrange buttons horizontally
        VBox buttonBox = new VBox(10, logoutButton, settingsButton, editProfileButton);
        Scene popupScene = new Scene(buttonBox, 150, 150);
        popupStage.setScene(popupScene);
        popupStage.setTitle("Profile");
        popupStage.getIcons().add(new Image("file:javafx\\homeservice\\src\\main\\java\\com\\insightcoders\\assets\\images\\userProfile.png"));
        popupStage.setResizable(false);
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setX(1100);
        popupStage.setY(100);
        popupStage.show();
    }

    public Scene homePageScene() {
        return homePageScene;
    }

}
