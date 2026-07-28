package com.sairam;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.Map;

import com.google.cloud.firestore.Firestore;
import com.sairam.controller.FirebaseInitialize;

import javafx.animation.FadeTransition;
import javafx.util.Duration;

public class StudentSignup {

    public static Scene getScene(Stage primaryStage) {
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        double screenWidth = screenBounds.getWidth();
        double screenHeight = screenBounds.getHeight();

        // Left Panel with Image
        Image image = new Image("https://img.freepik.com/premium-vector/illustration-young-woman-working-with-laptop-flat-style-vector-illustration_840648-164.jpg");
        ImageView imageView = new ImageView(image);
        imageView.setPreserveRatio(true);
        imageView.setFitWidth(screenWidth / 2);
        imageView.setFitHeight(screenHeight);

        VBox vbLeft = new VBox(imageView);
        vbLeft.setAlignment(Pos.CENTER);
        vbLeft.setPrefWidth(screenWidth / 2);
        vbLeft.setStyle("-fx-background-color: #D6E6FF;");

        // Right Panel (Signup Form)
        Text tx = new Text("Sign Up");
        tx.setFill(Color.BLUE);
        tx.setFont(Font.font("Arial", FontWeight.BOLD, 46));
        DropShadow ds = new DropShadow();
        ds.setColor(Color.ALICEBLUE);
        tx.setEffect(ds);

        Text tx1 = new Text("Create your new account");

        TextField nameField = new TextField();
        nameField.setPromptText("Enter your full name");
        nameField.setStyle("-fx-font-size:17");
        nameField.setMaxWidth(500);

        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");
        emailField.setStyle("-fx-font-size:17");
        emailField.setMaxWidth(500);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Create a password");
        passwordField.setStyle("-fx-font-size:17");
        passwordField.setMaxWidth(500);

        ComboBox<String> roleBox = new ComboBox<>();
        roleBox.getItems().add("Student");
        roleBox.setPromptText("Register as Student");
        roleBox.setStyle("-fx-font-size: 16; -fx-background-color: rgb(30, 136, 229); -fx-text-fill: white;");
        roleBox.setMaxWidth(500);

        Button registerBtn = new Button("Register");
        registerBtn.setStyle("-fx-font-size: 16; -fx-background-color: rgb(30, 136, 229); -fx-text-fill: white;");
        registerBtn.setOnAction(event -> {

            Map<String,String> myMap=new HashMap<>();
            String fullName = nameField.getText();
            myMap.put("name", fullName);
            

            System.out.println("------------------FULL NAME------------------"+fullName);
            String email = emailField.getText();
            myMap.put("email", email);
            String password = passwordField.getText();
            myMap.put("password", password);


            FirebaseAuthController authController = new FirebaseAuthController();
            boolean success = authController.registerStudent(email, password);

            Firestore db=FirebaseInitialize.db;

            db.collection("Users").document(email).set(myMap);

            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Registration Successful", "Account created successfully!");
                Map<String,String> userDetails = new Recuiterpage().getStudentData(email);

                // 🔥 SETTER LOGIC ADDED
                Profilepage.setStudentName(fullName);
                Profilepage.setStudentEmail(email);

                // Move to profile page
                Scene profileScene = Profilepage.getProfileScene(primaryStage,userDetails);
                primaryStage.setScene(profileScene);

            } else {
                showAlert(Alert.AlertType.ERROR, "Registration Failed", "Could not create account. Please try again.");
            }
        });

        Text tx3 = new Text("Or");

        Button loginBtn = new Button("Back to Login");
        loginBtn.setStyle("-fx-font-size: 16; -fx-background-color: rgb(30, 136, 229); -fx-text-fill: white;");

        VBox vbRight = new VBox(18, tx, tx1, nameField, emailField, passwordField, roleBox, registerBtn, tx3, loginBtn);
        vbRight.setAlignment(Pos.CENTER);
        vbRight.setPadding(new Insets(70));
        vbRight.setPrefWidth(screenWidth / 2);
        vbRight.setStyle("-fx-background-color: white;");

        // Combine Panels
        HBox root = new HBox(vbLeft, vbRight);
        root.setAlignment(Pos.CENTER);

        // Fade-in Animation
        FadeTransition ft = new FadeTransition(Duration.millis(2000), root);
        ft.setFromValue(0);
        ft.setToValue(1);
        ft.play();

        // Back to Login Button Action
        loginBtn.setOnAction(e -> {
            Scene loginScene = loginpage.getLoginScene(primaryStage);
            primaryStage.setScene(loginScene);
        });

        return new Scene(root, screenWidth, screenHeight);
    }

    // ✅ Show Alert Method Added
    private static void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null); // optional: remove header
        alert.setContentText(message);
        alert.showAndWait();
    }
}