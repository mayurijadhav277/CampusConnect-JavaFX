package com.sairam;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Course {

    public static Scene getCourseScene(Stage primaryStage) {

        String[] imgUrls = {
                "/Assets/operating-systems.jpg",
                "/Assets/javaprg.PNG",
                "/Assets/iot.jpeg",
                "/Assets/cloud-computing-.jpg",
                "/Assets/digital-marketing.jpg",
        };

        ImageView imgv = new ImageView(new Image(imgUrls[0]));
        imgv.setFitWidth(1533);
        imgv.setFitHeight(560);
        VBox v1 = new VBox(imgv);

        Timeline slideshow = new Timeline(new KeyFrame(Duration.seconds(2), event -> {
            int index = (int) (Math.random() * imgUrls.length);
            imgv.setImage(new Image(imgUrls[index]));
        }));
        slideshow.setCycleCount(Timeline.INDEFINITE);
        slideshow.play();

        HBox h = new HBox(25,
                createIconBox("20k+ Courses", "https://e7.pngegg.com/pngimages/575/29/png-clipart-computer-icons-instructor-led-training-course-education-toolbox-miscellaneous-blue.png"),
                createIconBox("Lifetime Access", "https://cdn4.iconfinder.com/data/icons/web-ui-color/128/Lock-1024.png"),
                createIconBox("Value for Money", "https://static.vecteezy.com/system/resources/previews/014/031/910/original/money-bag-icons-design-in-blue-circle-png.png"),
                createIconBox("Lifetime Support", "https://e7.pngegg.com/pngimages/595/895/png-clipart-handshaking-logo-communication-skill-business-information-customer-service-customer-support-icon-blue-service.png")
        );
        h.setPadding(new Insets(55));
        h.setAlignment(Pos.CENTER);

        Text tx1 = new Text("Our Popular Online Courses");
        tx1.setFont(new Font("Verdana", 30));
        VBox v2 = new VBox(tx1);
        v2.setAlignment(Pos.CENTER);

        HBox hb1 = new HBox(15);
        hb1.setPadding(new Insets(25));
        hb1.setAlignment(Pos.CENTER);
        hb1.getChildren().addAll(
                createCourseCard(new CourseData("UI/UX Design", "Learn the fundamentals of user interface and experience design using Figma.", "/Assets/UX.jpg"), primaryStage),
                createCourseCard(new CourseData("Web Development", "Master full-stack development with HTML, CSS, JavaScript and backend tools.", "/Assets/webd.jpg"), primaryStage),
                createCourseCard(new CourseData("Data Science", "Analyze and visualize data using Python, pandas, and machine learning models.", "/Assets/Data-Science.jpg"), primaryStage),
                createCourseCard(new CourseData("Mobile App Development", "Build powerful Android & iOS apps using Flutter and Kotlin.", "/Assets/mob app deve.png"), primaryStage)
        );

        HBox hb2 = new HBox(15);
        hb2.setPadding(new Insets(25));
        hb2.setAlignment(Pos.CENTER);
        hb2.getChildren().addAll(
                createCourseCard(new CourseData("Operating Systems", "Learn process scheduling, memory management, and OS architecture from scratch.", "/Assets/operating-systems.jpg"), primaryStage),
                createCourseCard(new CourseData("Java Programming", "Learn object-oriented programming in Java with hands-on examples and real-time projects.", "/Assets/javaprg.PNG"), primaryStage),
                createCourseCard(new CourseData("Full-Stack Web Development", "Become a full-stack developer with HTML, CSS, JS, Node.js, and MongoDB.", "/Assets/Full_Stack.png"), primaryStage),
                createCourseCard(new CourseData("Internet of Things (IoT)", "Create connected devices using Arduino, Raspberry Pi, and IoT cloud platforms.", "/Assets/iot.jpeg"), primaryStage)
        );

        HBox hb3 = new HBox(15);
        hb3.setPadding(new Insets(25));
        hb3.setAlignment(Pos.CENTER);
        hb3.getChildren().addAll(
                createCourseCard(new CourseData("Cloud Computing", "Dive into AWS, Azure, and Google Cloud to build scalable cloud solutions.", "/Assets/cloud-computing-.jpg"), primaryStage),
                createCourseCard(new CourseData("Machine Learning", "Understand algorithms like regression, SVM, and clustering using Python.", "/Assets/ML.jpg"), primaryStage),
                createCourseCard(new CourseData("Blockchain Technology", "Learn how blockchain works and build decentralized applications.", "/Assets/blockchain-technology.jpg"), primaryStage),
                createCourseCard(new CourseData("Digital Marketing", "Explore SEO, SEM, social media, and content marketing strategies.", "/Assets/digital-marketing.jpg"), primaryStage)
        );

        VBox v3 = new VBox(hb1, hb2, hb3);
        v3.setStyle("-fx-background-color: #bed7f6ff");

        // 🟡 Home button at bottom to go back to home/profile page
        Button homeBtn = new Button(" Home");
        homeBtn.setStyle("-fx-background-color: darkblue; -fx-text-fill: white;");
        homeBtn.setPrefHeight(40);
        homeBtn.setPrefWidth(150);
        homeBtn.setOnAction(e -> {
        Scene homeScene = Homepage.getHomepageScene(primaryStage);
            primaryStage.setScene(homeScene);
    });


        HBox homeBox = new HBox(homeBtn);
        homeBox.setAlignment(Pos.CENTER);
        homeBox.setPadding(new Insets(30));

        VBox fullLayout = new VBox(10, v1, h, v2, v3, homeBox);

        ScrollPane sp = new ScrollPane(fullLayout);
        Scene scene = new Scene(sp, 1533, 800);
        Platform.runLater(() -> sp.setVvalue(0.0));

        primaryStage.setTitle("Courses");
        primaryStage.setScene(scene);
        primaryStage.show();

        return scene;
    }

    private static HBox createIconBox(String text, String imageUrl) {
        ImageView icon = new ImageView(new Image(imageUrl));
        icon.setFitWidth(30);
        icon.setFitHeight(30);
        icon.setPreserveRatio(true);
        Text label = new Text(text);
        label.setFont(Font.font("Georgia", 14));
        label.setStyle("-fx-fill: black;");
        return new HBox(10, icon, label);
    }

    private static VBox createCourseCard(CourseData course, Stage stage) {
        ImageView imgV = new ImageView(new Image(course.imageUrl));
        imgV.setFitWidth(180);
        imgV.setFitHeight(100);
        imgV.setPreserveRatio(true);

        Label lb = new Label(course.title);
        lb.setFont(Font.font("Arial", 16));
        lb.setStyle("-fx-font-weight: bold;");

        Label lb2 = new Label(course.description);
        lb2.setWrapText(true);
        lb2.setFont(Font.font("Arial", 12));

        VBox card = new VBox(10, imgV, lb, lb2);
        card.setPadding(new Insets(10));
        card.setAlignment(Pos.CENTER);
        card.setPrefWidth(180);
        card.setPrefHeight(250);
        card.setStyle("-fx-background-color: #F8F9FA; -fx-border-color: #DDD; -fx-border-radius: 8; -fx-background-radius: 8;");

        card.setOnMouseClicked(e -> {
            VBox detailPage = getCourseDetailPage(course, stage, stage.getScene());
            Scene detailScene = new Scene(detailPage, 1533, 800);
            stage.setScene(detailScene);
        });

        return card;
    }

    private static VBox getCourseDetailPage(CourseData course, Stage stage, Scene mainScene) {
        ImageView imageView = new ImageView(new Image(course.imageUrl));
        imageView.setFitWidth(400);
        imageView.setFitHeight(250);
        imageView.setPreserveRatio(true);

        Label titleLabel = new Label(course.title);
        titleLabel.setFont(Font.font("Consol", 24));
        titleLabel.setStyle("-fx-font-weight: bold;");

        Label descLabel = new Label(course.description);
        descLabel.setWrapText(true);
        descLabel.setFont(Font.font("Arial", 16));

        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> stage.setScene(mainScene));

        VBox vbox = new VBox(20, imageView, titleLabel, descLabel, backBtn);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(100));
        vbox.setStyle("-fx-background-color: #f0f0f0;");

        return vbox;
    }

    private static class CourseData {
        String title, description, imageUrl;
        public CourseData(String title, String description, String imageUrl) {
            this.title = title;
            this.description = description;
            this.imageUrl = imageUrl;
        }
    }
}
