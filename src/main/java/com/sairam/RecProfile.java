package com.sairam;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import org.checkerframework.checker.units.qual.m;

import com.google.cloud.firestore.Firestore;
import com.sairam.controller.FirebaseInitialize;
import com.sairam.model.RecProfileData;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class RecProfile {
    static RecProfileData rd = new RecProfileData();
 
    public static Scene getScene(Stage primaryStage) {

        Image i1 = new Image("https://touchworldtechnology.com/wp-content/uploads/2024/01/customers-1024x962.png");
        ImageView iv1 = new ImageView(i1);
        iv1.setFitWidth(600);
        iv1.setFitHeight(600);

        VBox vb1 = new VBox(iv1);
        vb1.setAlignment(Pos.CENTER);
        vb1.setPadding(new Insets(30));

        Label lb = new Label("Recruiter Profile");
        lb.setFont(Font.font("Segoe UI", FontWeight.BOLD, 48));
        lb.setStyle("-fx-text-fill: #1832b5ff;");

        Text t1 = new Text("Name:");
        t1.setFont(Font.font("Segoe UI", 22));
        Text t2 = new Text("Company Name:");
        t2.setFont(Font.font("Segoe UI", 22));
        Text t3 = new Text("Position:");
        t3.setFont(Font.font("Segoe UI", 22));
        Text t4 = new Text("Experience:");
        t4.setFont(Font.font("Segoe UI", 22));
        Text t5 = new Text("Email Id:");
        t5.setFont(Font.font("Segoe UI", 22));
        Text t6 = new Text("Password:");
        t6.setFont(Font.font("Segoe UI", 22));

        VBox v1 = new VBox(35, t1, t2, t3, t4, t5, t6);
        v1.setAlignment(Pos.CENTER_LEFT);

        TextField tf1 = new TextField();
        tf1.setPromptText("Enter your name");
        TextField tf2 = new TextField();
        tf2.setPromptText("Enter your company name");
        TextField tf3 = new TextField();
        tf3.setPromptText("Enter your position");
        TextField tf4 = new TextField();
        tf4.setPromptText("Enter your experience");
        TextField tf5 = new TextField();
        tf5.setPromptText("Enter your email");
        TextField tf6 = new TextField();
        tf6.setPromptText("Enter your Password");

        for (TextField tf : new TextField[]{tf1, tf2, tf3, tf4, tf5, tf6}) {
            tf.setPrefWidth(400);
            tf.setPrefHeight(40);
            tf.setFont(Font.font("Segoe UI", 16));
        }

        VBox v2 = new VBox(25, tf1, tf2, tf3, tf4, tf5, tf6);
        v2.setAlignment(Pos.CENTER_LEFT);

        HBox hbox = new HBox(30, v1, v2);
        hbox.setAlignment(Pos.CENTER);

        Button btn1 = new Button("Save");
        btn1.setStyle("-fx-background-color: #193addff; -fx-text-fill: white; -fx-font-size: 18px;");
        btn1.setPrefWidth(120);
        btn1.setPrefHeight(45);

        btn1.setOnAction(e -> {
            FirebaseAuthController authController = new FirebaseAuthController();
            boolean success = authController.registerStudent(tf5.getText(), tf6.getText());

            Map<String,String> myMap=new HashMap<>();
            myMap.put("name", tf1.getText());
            myMap.put("companyName", tf2.getText());
            myMap.put("position", tf3.getText());
            myMap.put("experience", tf4.getText());
            myMap.put("emailId", tf5.getText());   
            myMap.put("password", tf6.getText());  

            Firestore db=FirebaseInitialize.db;
            db.collection("Users").document(tf5.getText()).set(myMap);
            // userEmail = tf5.getText();
            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Registration Successful", "Account created successfully!");

                Recuiterpage.setRecName(t5.getText());
                Recuiterpage.setRecEmail(t6.getText());

                // Move to profile page
            //    Scene profileScene = Recuiterpage.getScene(primaryStage,t5,t6);
            //    primaryStage.setScene(profileScene);

            } else {
                showAlert(Alert.AlertType.ERROR, "Registration Failed", "Could not create account. Please try again.");
            }
            rd.setT1(tf1.getText());
            rd.setT2(tf2.getText());
            rd.setT3(tf3.getText());
            rd.setT4(tf4.getText());
            rd.setT5(tf5.getText());
            rd.setT6(tf6.getText());

           

            try{
                handleSave(rd.getT1(), rd.getT2(), rd.getT3(), rd.getT4(), rd.getT5(), rd.getT6());
            }catch (Exception ie){
                ie.printStackTrace();
            }
            
        });


        VBox vb2 = new VBox(btn1);
        vb2.setAlignment(Pos.CENTER);
        vb2.setPadding(new Insets(20, 0, 0, 0));

        Button btn2 = new Button("Go To Recruiter's Dashboard");
        btn2.setStyle("-fx-background-color: #193addff; -fx-text-fill: white; -fx-font-size: 18px;");
        btn2.setPrefWidth(300);
        btn2.setPrefHeight(45);
        btn2.setOnAction(e -> { 
            String str=tf5.getText();
            System.out.println("------"+str);
            Map<String,String> myMap=new Recuiterpage().getRecruiterData(tf5.getText());
            System.out.println("ALL DATA : "+myMap);
            Scene recruiterScene = null;
            try {
                recruiterScene = Recuiterpage.getScene(primaryStage,myMap);
            } catch (IOException | InterruptedException | ExecutionException e1) {
                // TODO Auto-generated catch block
                e1.printStackTrace();
            } 
            primaryStage.setScene(recruiterScene);
            primaryStage.setFullScreen(false);
        });
   

        VBox v3 = new VBox(btn2);
        v3.setAlignment(Pos.CENTER);

        VBox vb3 = new VBox(50, lb, hbox, vb2, v3);
        vb3.setAlignment(Pos.CENTER);
        vb3.setPadding(new Insets(30));

        HBox hb1 = new HBox(60, vb1, vb3);
        hb1.setAlignment(Pos.CENTER);
        hb1.setPadding(new Insets(50));
        hb1.setStyle("-fx-background: #cfe6f5ff");

        return new Scene(hb1, 1533, 800);
    }
    private static void handleSave(String t1, String t2, String t3, String t4, String t5, String t6) {
    Map<String, Object> data = new HashMap<>();
    data.put("name", t1);
    data.put("companyName", t2);
    data.put("position", t3);
    data.put("experience", t4);
    data.put("emailId", t5);
    data.put("password", t6);

    try {
        FirebaseInitialize.addRecProfile("Users", t5, data); // "Recruiters" collection
        System.out.println(" Recruiter profile saved for: " + t1);
    } catch (InterruptedException | ExecutionException e) {
        System.err.println("Error saving recruiter profile: " + e.getMessage());
    }
}
private static void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null); // optional: remove header
        alert.setContentText(message);
        alert.showAndWait();
    }
}
