package com.sairam;

import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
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
import javafx.util.Duration;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.sairam.controller.FirebaseInitialize;

public class loginpage {
    static TextField txf = new TextField();
    static Map<String, String> userDetails;
    static Recuiterpage rp=new Recuiterpage();

    public static Scene getLoginScene(Stage primaryStage) {
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        double screenWidth = screenBounds.getWidth();
        double screenHeight = screenBounds.getHeight();
        Map<String, String> userDetails = null;

        // Load image
        InputStream imgStream = loginpage.class.getResourceAsStream("/Assets/image.png");
        ImageView imageView;
        if (imgStream != null) {
            Image image = new Image(imgStream);
            imageView = new ImageView(image);
            imageView.setPreserveRatio(true);
            imageView.setFitWidth(screenWidth / 2);
            imageView.setFitHeight(screenHeight);
        } else {
            imageView = new ImageView();
            System.out.println("Image not found. Check /Assets/image.png");
        }

        // Left VBox
        VBox vbLeft = new VBox(imageView);
        vbLeft.setAlignment(Pos.CENTER);
        vbLeft.setPrefWidth(screenWidth / 2);
        vbLeft.setStyle("-fx-background-color: #D6E6FF;");

        // Right VBox content
        Text tx = new Text("Login ");
        tx.setFill(Color.BLUE);
        tx.setFont(Font.font("Arial", FontWeight.BOLD, 46));
        DropShadow ds = new DropShadow();
        ds.setColor(Color.ALICEBLUE);
        tx.setEffect(ds);

        Text tx1 = new Text("Hey, enter your details to sign in to your account");

        txf.setPromptText("Enter your email");
        txf.setStyle("-fx-font-size:17");
        txf.setMaxWidth(500);

        PasswordField txf2 = new PasswordField();
        txf2.setPromptText("Enter your password");
        txf2.setStyle("-fx-font-size:17");
        txf2.setMaxWidth(500);

        ComboBox<String> roleComboBox = new ComboBox<>();
        roleComboBox.getItems().addAll("Student", "Recruiter");
        roleComboBox.setPromptText("Login as...");
        roleComboBox.setStyle("-fx-font-size:17");
        roleComboBox.setMaxWidth(500);

        Button btn = new Button("Login");
        btn.setStyle("-fx-font-size: 16; -fx-background-color: rgb(30, 136, 229); -fx-text-fill: white;");
        // btn.setOnAction(e->{
        //     Map<String,String> myMap=rp.getRecruiterData(txf.getText());
        // });
        // btn.setOnAction(new EventHandler<ActionEvent>() {

        // @Override
        // public void handle(ActionEvent arg0) {

        // Firestore db=FirebaseInitialize.db;
        // DocumentSnapshot document=null;
        // try {
        // document=db.collection("Users").document(txf.getText()).get().get();
        // } catch (InterruptedException e) {
        // // TODO Auto-generated catch block
        // e.printStackTrace();
        // } catch (ExecutionException e) {
        // // TODO Auto-generated catch block
        // e.printStackTrace();
        // }

        // String companyName=document.getString("companyName");
        // String name=document.getString("name");

        // userDetails.put("companyName", companyName);
        // userDetails.put("name", name);
        // }

        // });

        Button btn1 = new Button("Sign Up");
        btn1.setStyle("-fx-font-size: 16; -fx-background-color: rgb(30, 136, 229); -fx-text-fill: white;");

        Text tx3 = new Text("Or");

        VBox vbRight = new VBox(18, tx, tx1, txf, txf2, roleComboBox, btn, tx3, btn1);
        vbRight.setAlignment(Pos.CENTER);
        vbRight.setPadding(new Insets(70));
        vbRight.setPrefWidth(screenWidth / 2);
        vbRight.setStyle("-fx-background-color: white;");

        // Root
        HBox root = new HBox(vbLeft, vbRight);
        root.setAlignment(Pos.CENTER);

        // Fade effect
        FadeTransition ft = new FadeTransition(Duration.millis(2000), root);
        ft.setFromValue(0);
        ft.setToValue(1);
        ft.play();

        btn.setOnAction(e -> {
            String email = txf.getText();
            String password = txf2.getText();
            String role = roleComboBox.getValue();

            if (email.isEmpty() || password.isEmpty()) {
                showAlert("Missing Fields", "Please enter both email and password.");
                return;
            }

            if (role == null) {
                showAlert("Role Not Selected", "Please select a role (Student or Recruiter) to continue.");
                return;
            }

            FirebaseAuthController authController = new FirebaseAuthController();
            boolean isAuthenticated = authController.signInWithEmailAndPassword(email, password);

            if (isAuthenticated) {
                switch (role.toLowerCase()) {
                    case "student":
                        Map<String, String> myMap = new Recuiterpage().getStudentData(email);
                        System.out.println("------------STUDENT MAP : "+myMap);
                        Profilepage.setStudentName(txf.getText()); 
                        Profilepage.setStudentEmail(email);
                        Scene homeScene = Homepage.getHomeScene(primaryStage, myMap);
                        primaryStage.setScene(homeScene);
                        break;
                    case "recruiter":
                      
                        Map<String, String> myMap1 = new Recuiterpage().getRecruiterData(email);
                        Scene recruiterScene = null;
                        try {
                            recruiterScene = Recuiterpage.getScene(primaryStage, myMap1);
                        } catch (IOException | InterruptedException | ExecutionException e1) {
                            // TODO Auto-generated catch block
                            e1.printStackTrace();
                        }
                        primaryStage.setScene(recruiterScene);

                        break;
                    default:
                        showAlert("Invalid Role", "Invalid role selected.");
                }
            } else {
                showAlert("Login Failed", "Invalid email or password. Please try again.");
            }
        });

        btn1.setOnAction(e -> {
            String role = roleComboBox.getValue();

            if (role == null) {
                showAlert("Role Not Selected", "Please select a role to continue.");
                return;
            }

            switch (role.toLowerCase()) {
                case "student":
                    Scene signupScene = StudentSignup.getScene(primaryStage);
                    primaryStage.setScene(signupScene);
                    break;

                case "recruiter":
                    Scene recruiterSignupScene = RecProfile.getScene(primaryStage);
                    primaryStage.setScene(recruiterSignupScene);
                    break;

                default:
                    showAlert("Invalid Role", "Invalid role selected.");
            }
        });

        return new Scene(root, screenWidth, screenHeight);
    }

    private static void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static Map<String, String> getUserData() {

        // Map<String,String> userDetails = new HashMap<>();
        Firestore db = FirebaseInitialize.db;
        DocumentSnapshot document = null;
        try {

            document = db.collection("Users").document(txf.getText()).get().get();
        } catch (InterruptedException e) {

            e.printStackTrace();
        } catch (ExecutionException e) {

            e.printStackTrace();
        }

        String companyName = document.getString("companyName");
        String name = document.getString("name");

        userDetails.put("companyName", companyName);
        userDetails.put("name", name);

        return userDetails;
    }

}
