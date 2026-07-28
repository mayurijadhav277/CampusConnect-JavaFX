package com.sairam;

import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Launchpage extends Application {

    @Override
    public void start(Stage primaryStage) {
        // ===== NAVBAR =====
        HBox navBar = new HBox(20);
        navBar.setPadding(new Insets(30));
        navBar.setAlignment(Pos.CENTER_LEFT);
        navBar.setStyle("-fx-background-color: #2c2ccf;");

        Label logoText = new Label("Campus Connect");
        logoText.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        logoText.setTextFill(Color.WHITE);

        HBox logoBox = new HBox(10, logoText);
        logoBox.setAlignment(Pos.CENTER_LEFT);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox navLinks = new HBox(15);
        String[] links = {"Courses", "About Us", "Contact Us"};
        for (String text : links) {
            Label link = new Label(text);
            link.setTextFill(Color.WHITE);
            link.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
            link.setOnMouseEntered(e -> link.setStyle("-fx-underline: true; -fx-text-fill: yellow;"));
            link.setOnMouseExited(e -> link.setStyle("-fx-text-fill: white;"));
            navLinks.getChildren().add(link);
        }

        Button getStartedNav = new Button("Explore");
        getStartedNav.setStyle("-fx-background-color: yellow; -fx-text-fill: black;");
        getStartedNav.setOnMouseEntered(e -> getStartedNav.setStyle("-fx-background-color: white; -fx-text-fill: black;"));
        getStartedNav.setOnMouseExited(e -> getStartedNav.setStyle("-fx-background-color: yellow; -fx-text-fill: black;"));

       

        navBar.getChildren().addAll(logoBox, spacer, navLinks, getStartedNav);

        // ===== BADGE ABOVE TITLE =====
        Label badgeLabel = new Label("#1 Connecting Platform");
        badgeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        badgeLabel.setTextFill(Color.WHITE);
        badgeLabel.setStyle(
                "-fx-background-color: #1e1ed0;" +
                        "-fx-padding: 10 20 10 20;" +
                        "-fx-background-radius: 25;" +
                        "-fx-border-radius: 25;" +
                        "-fx-border-color: white;" +
                        "-fx-border-width: 1;"
        );
        HBox badgeBox = new HBox(badgeLabel);
        badgeBox.setAlignment(Pos.CENTER_LEFT);

        // ===== TITLE SECTION =====
        Label title = new Label("Connecting Campus");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        title.setTextFill(Color.ORANGE);

        Label subtitle = new Label("Creating Communities");
        subtitle.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        subtitle.setTextFill(Color.ORANGE);

        Label description = new Label("Turning Skills into Stories, Connection into Careers.");
        description.setFont(Font.font("Arial", FontWeight.MEDIUM, 20));
        description.setTextFill(Color.WHITE);

        Button getStarted = new Button("Get Started");
        Button learnMore = new Button("Learn More");

        for (Button btn : new Button[]{getStarted, learnMore}) {
            btn.setStyle(
                    "-fx-background-color: ORANGE;" +
                            "-fx-padding: 10 20;" +
                            "-fx-background-radius: 25;" +
                            "-fx-border-radius: 25;" +
                            "-fx-border-color: white;" +
                            "-fx-border-width: 1;"
            );
        }

         getStarted.setOnAction(e -> {
            Scene loginScene = loginpage.getLoginScene(primaryStage);
            
            primaryStage.setScene(loginScene);
        });

        HBox buttonsBox = new HBox(30, getStarted, learnMore);
        buttonsBox.setAlignment(Pos.CENTER_LEFT);

        VBox textSection = new VBox(25, badgeBox, title, subtitle, description, buttonsBox);
        textSection.setAlignment(Pos.CENTER_LEFT);

        // ===== PROFILE IMAGE =====
        Image profile = new Image("Assets/student.png");
        ImageView profileImage = new ImageView(profile);
        profileImage.setFitWidth(200);
        profileImage.setPreserveRatio(true);
        profileImage.setSmooth(true);
        profileImage.setEffect(new DropShadow(20, Color.GRAY));

        VBox profileBox = new VBox(profileImage);
        profileBox.setPadding(new Insets(25));
        profileBox.setAlignment(Pos.CENTER);
        profileBox.setStyle("-fx-background-color: white; -fx-background-radius: 15px;");
        profileBox.setEffect(new DropShadow(120, Color.BLACK));

        // ===== TEXT BOXES =====
        Label text1 = new Label("📚 Turning Campuses into Career Launchpads");
        text1.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        Label desc1 = new Label("24/7 access to all resources.");
        VBox textBox1 = new VBox(10, text1, desc1);
        textBox1.setPadding(new Insets(10));
        textBox1.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        textBox1.setAlignment(Pos.CENTER_LEFT);
        textBox1.setEffect(new DropShadow(8, Color.GRAY));

        Label text2 = new Label("🎯 Career Focused");
        text2.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        Label desc2 = new Label("Recognized by top recruiters across industries");
        VBox textBox2 = new VBox(10, text2, desc2);
        textBox2.setPadding(new Insets(10));
        textBox2.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        textBox2.setAlignment(Pos.CENTER_LEFT);
        textBox2.setEffect(new DropShadow(8, Color.GRAY));

        // ===== ICONS =====
        ImageView icon1 = new ImageView(new Image("Assets/icona.png"));
        icon1.setFitWidth(40);
        icon1.setFitHeight(40);
        icon1.setClip(new Circle(20, 20, 20));

        ImageView icon2 = new ImageView(new Image("Assets/iconb.png"));
        icon2.setFitWidth(40);
        icon2.setFitHeight(40);
        icon2.setClip(new Circle(20, 20, 20));

        ImageView icon3 = new ImageView(new Image("Assets/iconc.png"));
        icon3.setFitWidth(40);
        icon3.setFitHeight(40);
        icon3.setClip(new Circle(20, 20, 20));

        HBox iconBox = new HBox(20, icon1, icon2, icon3);
        iconBox.setAlignment(Pos.CENTER);

        Label iconCaption = new Label("Trusted by 100+ campuses and student communities.");
        iconCaption.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 12));
        iconCaption.setTextFill(Color.BLACK);
        iconCaption.setWrapText(true);
        iconCaption.setAlignment(Pos.CENTER);

        VBox iconContainer = new VBox(10, iconBox, iconCaption);
        iconContainer.setAlignment(Pos.CENTER);
        iconContainer.setPadding(new Insets(10));
        iconContainer.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        iconContainer.setEffect(new DropShadow(10, Color.rgb(0, 0, 0, 0.2)));

        VBox rightBoxes = new VBox(30, textBox1, iconContainer, textBox2);
        rightBoxes.setAlignment(Pos.TOP_LEFT);

        HBox rightInfo = new HBox(40, profileBox, rightBoxes);
        rightInfo.setAlignment(Pos.CENTER_LEFT);

        // ===== MAIN CONTENT =====
        HBox mainContent = new HBox(100, textSection, rightInfo);
        mainContent.setPadding(new Insets(60));

        // ===== ROOT LAYOUT =====
        VBox root = new VBox(navBar, mainContent);
        root.setStyle("-fx-background-color: #3e3ed0;");

        // ===== FULL SCREEN SETUP =====
        Rectangle2D screenBounds = Screen.getPrimary().getBounds();
        Scene scene = new Scene(root, screenBounds.getWidth(), screenBounds.getHeight());

        FadeTransition fade = new FadeTransition(Duration.seconds(4.0), root);
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.play();

        primaryStage.setScene(scene);
        primaryStage.setTitle("Campus Connect");
        primaryStage.setMaximized(true);
        primaryStage.show();
    }
}