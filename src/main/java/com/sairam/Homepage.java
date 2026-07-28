package com.sairam;

import java.util.Map;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class Homepage {
   static Map<String, String> userDetails;
    public static Scene getHomeScene(Stage primaryStage,Map<String, String> userDetails) {
        Homepage.userDetails = userDetails; // Store user details for later use
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        double screenWidth = screenBounds.getWidth();
        double screenHeight = screenBounds.getHeight();

        Text tx = new Text("Welcome to CampusConnect");
        tx.setFont(Font.font("Times New Roman", 50));
        tx.setStyle("-fx-fill: #1739a8ff;");

        VBox vb = new VBox(tx);
        vb.setPadding(new Insets(30, 0, 0, 40));

        Pane pane = new Pane();

        Button btn1 = createFancyButton("Profile", "https://cdn-icons-png.flaticon.com/512/3135/3135717.png");
        btn1.setLayoutX(200);
        btn1.setLayoutY(400);
        btn1.setOnAction(e -> {
            Scene profileScene = Profilepage.getProfileScene(primaryStage,userDetails);
            primaryStage.setScene(profileScene);
            primaryStage.setFullScreen(false);
        });



        Button btn2 = createFancyButton("Courses", "https://cdn-icons-png.flaticon.com/512/3135/3135755.png");
        btn2.setLayoutX(400);
        btn2.setLayoutY(320);
        btn2.setOnAction(e -> {
            Scene courseScene = Course.getCourseScene(primaryStage);
            primaryStage.setScene(courseScene);
            primaryStage.setFullScreen(false);
        });

        Button btn3 = createFancyButton("Projects", "https://cdn-icons-png.flaticon.com/512/1055/1055687.png");
        btn3.setLayoutX(600);
        btn3.setLayoutY(260);
        btn3.setOnAction(e -> {
            Scene projectScene = project.getProjectScene(primaryStage); // static method from ProjectPage
            primaryStage.setScene(projectScene);
            primaryStage.setFullScreen(false);
        });

        

        Button btn4 = createFancyButton("Notes", "https://cdn-icons-png.flaticon.com/512/2232/2232688.png");
        btn4.setLayoutX(800);
        btn4.setLayoutY(170);
        btn4.setOnAction(e -> {
            Scene notesScene = Notes.getNotesScene(primaryStage);
            primaryStage.setScene(notesScene);
            primaryStage.setFullScreen(false);
        });



        Button btn5 = createFancyButton("Explore", "https://cdn-icons-png.flaticon.com/512/681/681494.png");
        btn5.setLayoutX(1000);
        btn5.setLayoutY(120);
        btn5.setOnAction(e -> {
            Scene exploreScene = Explorepage.getExploreScene(primaryStage);
            primaryStage.setScene(exploreScene);
            primaryStage.setFullScreen(false);
        });



        Button btn6 = createFancyButton("About Us", "https://cdn-icons-png.flaticon.com/512/1946/1946429.png");
        btn6.setLayoutX(1200);
        btn6.setLayoutY(60);
        btn6.setOnAction(e -> {
            Scene aboutScene = Aboutpage.getAboutScene(primaryStage);
            primaryStage.setScene(aboutScene);
            primaryStage.setFullScreen(false);
        });


        pane.getChildren().addAll(btn1, btn2, btn3, btn4, btn5, btn6);
        
        Button logout = new Button("Logout");
        logout.setOnAction(e -> {
            Scene loginScene = loginpage.getLoginScene(primaryStage);
            primaryStage.setScene(loginScene);
            primaryStage.setFullScreen(false);
        });
        logout.setStyle("-fx-font-size: 20; -fx-background-color: rgba(239, 242, 245, 1); -fx-text-fill: rgba(10, 107, 191, 1);");
        logout.setPrefWidth(190);
        logout.setPrefHeight(45);
        VBox logoutbox = new VBox(logout);
        logoutbox.setAlignment(Pos.CENTER);

        VBox vb1 = new VBox(20, vb, pane, logoutbox);
        Scene sc = new Scene(vb1, screenWidth, screenHeight);

        vb1.setStyle(
            "-fx-background-image: url('https://static.vecteezy.com/system/resources/previews/022/426/969/original/abstract-blue-wavy-presentation-background-with-copy-space-for-text-vector.jpg');" +
            "-fx-background-size: cover;"
        );

        return sc;
    }

    private static Button createFancyButton(String text, String iconUrl) {
        Button button = new Button(text);
        ImageView icon = new ImageView(new Image(iconUrl));
        icon.setFitWidth(50);
        icon.setFitHeight(50);

        button.setGraphic(icon);
        button.setFont(Font.font("Verdana", 18));
        button.setPrefSize(150, 150);
        button.setStyle(
            "-fx-background-radius: 15;" +
            "-fx-font-weight: bold;" +
            "-fx-content-display: top;" +
            "-fx-background-color: #d4dde8ff;" +
            "-fx-text-fill: #333;" +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 8, 0, 2, 4);"
        );

        return button;
    }

    public static Scene getHomepageScene(Stage stage) {
        return getHomeScene(stage,userDetails);
    }
}