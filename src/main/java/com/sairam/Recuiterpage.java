package com.sairam;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.geometry.*;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.ExecutionException;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.sairam.controller.FirebaseInitialize;

public class Recuiterpage {

    private static List<VBox> allStudentCards = new ArrayList<>();
    static Map<String,String> myMap;
    // Map<String,String> userDetails;

    private static String recName = "Default Student";
    private static String studentEmail = "student@example.com";

    public static void setRecName(String name) {
        recName = name;
    }

    public static void setRecEmail(String email) {
        studentEmail = email;
    }

    
    public static Scene getScene(Stage stage,Map<String,String> myMap) throws IOException, InterruptedException, ExecutionException {
        Recuiterpage.myMap=myMap;
        String name = myMap.get("name");
        String companyNameText = myMap.get("companyName");

        FirebaseInitialize firebaseInitialize = new FirebaseInitialize();

        ImageView profileImage = new ImageView("file:demo/src/main/resources/Assets/r.png");
        profileImage.setFitHeight(80);
        profileImage.setFitWidth(80);
        profileImage.setPreserveRatio(true);
        profileImage.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0.3, 0, 2);");

        Label appLogo = new Label("RECRUITER");
        appLogo.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 22));
        appLogo.setTextFill(Color.WHITE);

        List<QueryDocumentSnapshot> documents = FirebaseInitialize.db.collection("Users").get().get().getDocuments();
        if (!documents.isEmpty()) {
            QueryDocumentSnapshot document = documents.get(0);  // Assuming the first recruiter
            name = document.getString("name") != null ? document.getString("name") : "Unknown";
            companyNameText = document.getString("companyName") != null ? document.getString("companyName") : "Unknown Company";
        }

        // public Recuiterpage(Map<String,String> userDetails) {
        //     this.name = userDetails.get("name");
        //     this.companyName = userDetails.get("companyName");
        // }

        // name = document.getString(action) ? userDetails.put("name", document.getString("name")) : myMap.put("name");
        // companyName = document.getString(action) ? userDetails.put("name",document.getString("companyName")) : myMap.put("companyName");

        Text recruiterName = new Text(myMap.get("name"));
        recruiterName.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        recruiterName.setFill(Color.WHITE);

        Label companyName = new Label(myMap.get("companyName"));
        companyName.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        companyName.setTextFill(Color.WHITE);

        Label roleLabel = new Label("Welcome " + myMap.get("name"));
        roleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        roleLabel.setTextFill(Color.WHITE);

        Label subtitle = new Label("Student Profile Preview");
        subtitle.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        subtitle.setTextFill(Color.WHITE);

        Button logout = new Button("Logout");
        logout.setOnAction(e -> {
            Scene loginScene = loginpage.getLoginScene(stage);
            stage.setScene(loginScene);

        });
        VBox lout = new VBox(logout); 
        logout.setAlignment(Pos.BOTTOM_CENTER);
        logout.setStyle("-fx-font-size: 16px; -fx-background-color: #f8f9faff; -fx-text-fill: #0846e1ff;");
        logout.setPrefWidth(95);
        logout.setPrefHeight(40);

        VBox sideBar = new VBox(15, profileImage, appLogo, recruiterName, companyName, roleLabel, subtitle, lout);
        sideBar.setAlignment(Pos.TOP_LEFT);
        sideBar.setPadding(new Insets(40, 20, 20, 20));
        sideBar.setPrefWidth(220);
        sideBar.setStyle("-fx-background-color: linear-gradient(to bottom right, #7b61ff, #48b1f3);"
                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0.3, 0, 3);");

        Separator verticalLine = new Separator(Orientation.VERTICAL);
        verticalLine.setPrefHeight(400);
        verticalLine.setStyle("-fx-background-color: #ccc;");

        TextField searchField = new TextField();
        searchField.setPromptText("Search student...");
        searchField.setPrefWidth(250);

        HBox searchBox = new HBox(searchField);
        searchBox.setAlignment(Pos.CENTER_LEFT);
        searchBox.setPadding(new Insets(0, 0, 10, 0));

        Label profileHeading = new Label("Student Profiles");
        profileHeading.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        profileHeading.setTextFill(Color.web("#333"));

        VBox studentListContainer = new VBox(20);
        studentListContainer.setAlignment(Pos.TOP_LEFT);

        addStudentCard("Sairam Pardeshi", "SKNCOE, Pune", "Java, Flutter, IoT", studentListContainer);
        addStudentCard("Jiya Patel", "PCCOE, Pune", "Python, Data Science, Firebase", studentListContainer);
        addStudentCard("Abhijeet Kulkarni", "VIIT, Pune", "Android, ML, Java", studentListContainer);
        addStudentCard("Sudarshan Patil", "MIT WPU, Pune", "JavaFX, Firebase, Cloud", studentListContainer);
        addStudentCard("Yashasvi Mahadule", "COEP, Pune", "Blockchain, Solidity", studentListContainer);
        addStudentCard("Raj Verma", "VIT, Pune", "Cybersecurity, Python", studentListContainer);
        addStudentCard("Anurag Singh", "JSPM, Pune", "React, Node.js, MongoDB", studentListContainer);
        addStudentCard("Yash Joshi", "DY Patil, Pune", "Flutter, Firebase", studentListContainer);
        addStudentCard("Ayush Pachpute", "Sinhgad, Pune", "AI, ML, Deep Learning", studentListContainer);

        ScrollPane scrollPane = new ScrollPane(studentListContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color: transparent;");

        VBox studentProfileBox = new VBox(20, searchBox, profileHeading, scrollPane);
        studentProfileBox.setPadding(new Insets(40));
        studentProfileBox.setAlignment(Pos.TOP_LEFT);
        studentProfileBox.setStyle("-fx-background-color: #f4f7fa;");
        HBox.setHgrow(studentProfileBox, Priority.ALWAYS);

        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            String query = newVal.toLowerCase(Locale.ROOT).trim();
            studentListContainer.getChildren().clear();
            if (query.isEmpty()) {
                studentListContainer.getChildren().addAll(allStudentCards);
            } else {
                for (VBox card : allStudentCards) {
                    Label nameLabel = (Label) card.getChildren().get(0);
                    if (nameLabel.getText().toLowerCase(Locale.ROOT).contains(query)) {
                        studentListContainer.getChildren().add(card);
                    }
                }
            }
        });

        HBox mainLayout = new HBox(30, sideBar, verticalLine, studentProfileBox);
        mainLayout.setPadding(new Insets(20));

        return new Scene(mainLayout, 1533, 800);
    }

    private static void addStudentCard(String name, String college, String skills, VBox container) {
        VBox card = createStudentCard(name, college, skills);
        allStudentCards.add(card);
        container.getChildren().add(card);
    }

    private static VBox createStudentCard(String name, String college, String skills) {
        Label nameLabel = new Label(name);
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        Label collegeLabel = new Label(college);
        collegeLabel.setFont(Font.font("Arial", 13));
        collegeLabel.setTextFill(Color.GRAY);

        Label skillsLabel = new Label("Skills: " + skills);
        skillsLabel.setFont(Font.font("Arial", 13));

        Button viewResumeButton = new Button("View Resume");
        viewResumeButton.setStyle("-fx-background-color: #5a9af5; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;");

        Button approveButton = new Button("Approve");
        approveButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;");

        viewResumeButton.setOnAction(e -> System.out.println("Opening resume for " + name));
        approveButton.setOnAction(e -> System.out.println(name + " approved!"));

        HBox buttonBox = new HBox(15, viewResumeButton, approveButton);
        buttonBox.setAlignment(Pos.CENTER_LEFT);
        buttonBox.setPadding(new Insets(10, 0, 0, 0));

        VBox card = new VBox(8, nameLabel, collegeLabel, skillsLabel, buttonBox);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: #ffffff;"
                + "-fx-border-color: #dcdcdc;"
                + "-fx-border-radius: 10;"
                + "-fx-background-radius: 10;"
                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);");
        card.setPrefWidth(400);
        return card;
    }

    public Map<String,String> getRecruiterData(String email){
        Map<String,String> myMap=new HashMap<>();
       
        DocumentSnapshot document=null;
        try {
             document=FirebaseInitialize.db.collection("Users").document(email).get().get();
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (ExecutionException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        if(document.exists()){
            myMap.put("companyName", document.getString("companyName"));
            myMap.put("emailId", document.getString("emailId"));
            myMap.put("experience", document.getString("experience"));
            myMap.put("name", document.getString("name"));
            myMap.put("position", document.getString("position"));
            myMap.put("skills", document.getString("skills"));
        }else{
            System.out.println("Document do not exists");
        }

        return myMap;
    }

     public Map<String,String> getStudentData(String email){
        Map<String,String> myMap=new HashMap<>();
       
        DocumentSnapshot document=null;
        try {
             document=FirebaseInitialize.db.collection("Users").document(email).get().get();
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (ExecutionException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        if(document.exists()){
            myMap.put("name", document.getString("name"));
            myMap.put("email", document.getString("email"));
           
            myMap.put("password", document.getString("password"));
            
        }else{
            System.out.println("Document do not exists");
        }

        return myMap;
    }

    public static Scene getScene(Stage primaryStage, Text t5, Text t6) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getScene'");
    }
}
