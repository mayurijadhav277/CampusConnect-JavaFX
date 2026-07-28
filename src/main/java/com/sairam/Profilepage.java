package com.sairam;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.firebase.cloud.FirestoreClient;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.File;
import java.net.URL;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Profilepage {

    private static String studentName = "Default Student";
    private static String studentEmail = "student@example.com";
    static Map<String, String> userDetails=null;

    public static void setStudentName(String name) {
        System.out.println("Setting student name: " + name);
        studentName = name;
    }

    public static void setStudentEmail(String email) {
        studentEmail = email;
    }

    private VBox rootContainer;
    private static final String[] SEMESTERS = {
            "I", "II", "III", "IV", "V", "VI", "VII", "VIII"
    };
    private static final String[] CGPA_VALUES = {
            "", "", "", "", "", "", "", ""
    };

    public static Scene getProfileScene(Stage stage,Map<String, String> userDetails) {
        Profilepage.userDetails=userDetails;
        String name =userDetails.get("name");
    
        String email = userDetails.get("email");
        
        VBox sidebar = createSidebar(stage, name, email);
        VBox header = createHeader(name);
        VBox cards = createContentCards();

        VBox rootContainer = new VBox(header, cards);
        ScrollPane scrollPane = new ScrollPane(rootContainer);
        scrollPane.setFitToWidth(true);
        HBox.setHgrow(scrollPane, Priority.ALWAYS);

        HBox layout = new HBox(sidebar, scrollPane);
        return new Scene(layout, 1533, 800);
    }

    private static VBox createSidebar(Stage stage, String name, String emailId) {
        VBox sidebar = new VBox(20);
        sidebar.setPadding(new Insets(30));
        sidebar.setPrefWidth(300);
        sidebar.setStyle("-fx-background-color: white; -fx-border-color: #e0e0e0;");

        Label logo = new Label("     CampusConnect");
        logo.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        logo.setTextFill(Color.web("#f57c00"));

        VBox nav = new VBox(15);
        nav.setPadding(new Insets(20, 0, 20, 0));

        Button homeBtn = createStyledButton("Home", "#1976d2");
        homeBtn.setOnAction(e -> {
            Scene homeScene = Homepage.getHomepageScene(stage);
            stage.setScene(homeScene);
        });

        Button courseBtn = createStyledButton("Courses", "#1976d2");
        Button projectBtn = createStyledButton("Project", "#1976d2");
        Button notesBtn = createStyledButton("Notes", "#1976d2");
        Button exploreBtn = createStyledButton("Explore", "#1976d2");
        Button contactBtn = createStyledButton("Contact", "#1976d2");

        nav.getChildren().addAll(
            homeBtn, courseBtn, projectBtn, notesBtn, exploreBtn, contactBtn
        );

        Button exportBtn = new Button("Export as Image");
        exportBtn.setStyle("-fx-background-color: #00796b; -fx-text-fill: white;");
        exportBtn.setMaxWidth(Double.MAX_VALUE);
        exportBtn.setOnAction(e -> showAlert("Export Disabled", "Image export is disabled."));

        Button uploadProjectBtn = new Button("Upload Project");
        uploadProjectBtn.setStyle("-fx-background-color: #0288d1; -fx-text-fill: white;");
        uploadProjectBtn.setMaxWidth(Double.MAX_VALUE);
        uploadProjectBtn.setOnAction(e -> showAlert("Upload Project", "Upload project dialog would appear."));

        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle("-fx-background-color: #d32f2f; -fx-text-fill: white;");
        logoutBtn.setMaxWidth(Double.MAX_VALUE);
        logoutBtn.setOnAction(e -> showAlert("Logout", "You have been logged out."));

        VBox userInfo = new VBox(5, new Label(name), new Label(studentEmail));
        userInfo.setPadding(new Insets(10));
        userInfo.setStyle("-fx-background-color: #f6f6f6;");

        sidebar.getChildren().addAll(logo, nav, new Separator(), exportBtn, uploadProjectBtn, logoutBtn, userInfo);
        return sidebar;
    }

    private static Button createStyledButton(String text, String colorHex) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setFont(Font.font("Arial", FontWeight.MEDIUM, 14));
        btn.setStyle("-fx-background-color: " + colorHex + "; -fx-text-fill: white; -fx-background-radius: 6;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: derive(" + colorHex + ", 20%); -fx-text-fill: white; -fx-background-radius: 6;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + colorHex + "; -fx-text-fill: white; -fx-background-radius: 6;"));
        return btn;
    }

    private static VBox createHeader(String name) {
        VBox studentSection = new VBox();
        studentSection.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #0d47a1, #1976d2); -fx-background-radius: 15; -fx-padding: 20;");
        studentSection.setSpacing(20);

        Label date = new Label("Tuesday, 5 August");
        date.setFont(Font.font(14));
        date.setTextFill(Color.WHITE);

        HBox topBar = new HBox(date);
        topBar.setPadding(new Insets(10));
        topBar.setAlignment(Pos.CENTER_LEFT);

        ImageView profileImage;
        URL imageUrl = Profilepage.class.getResource("/Assets/iconb.png");

        if (imageUrl != null) {
            profileImage = new ImageView(new Image(imageUrl.toExternalForm()));
        } else {
            profileImage = new ImageView();
            System.err.println("⚠ Image not found at /Assets/iconb.png");
        }

        profileImage.setFitWidth(120);
        profileImage.setFitHeight(120);
        profileImage.setClip(new Circle(60, 60, 60));
        profileImage.setEffect(new DropShadow(10, Color.LIGHTBLUE));

        Button uploadBtn = new Button("+");
        uploadBtn.setFont(Font.font(14));
        uploadBtn.setPrefSize(30, 30);
        uploadBtn.setStyle("-fx-background-radius: 50%; -fx-background-color: #1e88e5; -fx-text-fill: white;");

        StackPane imageStack = new StackPane(profileImage, uploadBtn);
        StackPane.setAlignment(uploadBtn, Pos.BOTTOM_RIGHT);

        Label nameLabel = new Label(Profilepage.userDetails.get("name"));
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        nameLabel.setTextFill(Color.WHITE);

        Label locationLabel = new Label("Student\nIndia");
        locationLabel.setFont(Font.font(16));
        locationLabel.setTextFill(Color.web("#bbdefb"));

        VBox infoBox = new VBox(5, nameLabel, locationLabel);
        infoBox.setAlignment(Pos.CENTER_LEFT);

        HBox headerBox = new HBox(20, imageStack, infoBox);
        headerBox.setAlignment(Pos.CENTER_LEFT);
        headerBox.setPadding(new Insets(10));

        studentSection.getChildren().addAll(topBar, headerBox);
        return studentSection;
    }

    private static VBox createContentCards() {
        VBox content = new VBox(15);
        content.setPadding(new Insets(10));
        content.getChildren().addAll(
            createCard("Personal Information", new String[]{"Phone", "DOB", "Role"}),
            createCard("Address", new String[]{"Country", "City", "Postal Code"}),
            createTextCard("Skills", "List your skills here..."),
            createTextCard("Projects", "Describe your projects..."),
            createCard("Education", new String[]{"SSC", "HSC", "Current Year", "University"}),
            createAcademicsCard()
        );
        return content;
    }

    private static TitledPane createCard(String title, String[] fields) {
        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(10);
        grid.setPadding(new Insets(10));
        for (int i = 0; i < fields.length; i++) {
            grid.addRow(i, new Label(fields[i]), new TextField());
        }
        Button saveBtn = new Button("Save");
        saveBtn.setOnAction(e -> {
            Map<String, Object> data = new HashMap<>();
            for (int i = 0; i < fields.length; i++) {
                TextField tf = (TextField) grid.getChildren().get(i * 2 + 1);
                data.put(fields[i], tf.getText());
            }
            Firestore db = FirestoreClient.getFirestore();
            DocumentReference docRef = db.collection("students").document(studentEmail);
            docRef.collection("profile").document(title).set(data);
        });
        VBox box = new VBox(10, grid, saveBtn);
        box.setStyle("-fx-background-color: #7bb0e9ff;");
        return new TitledPane(title, box);
    }

    private static TitledPane createTextCard(String title, String hint) {
        TextArea area = new TextArea();
        area.setPromptText(hint);
        Button saveBtn = new Button("Save");
        saveBtn.setOnAction(e -> {
            Map<String, Object> data = new HashMap<>();
            data.put("content", area.getText());
            Firestore db = FirestoreClient.getFirestore();
            DocumentReference docRef = db.collection("students").document(studentEmail);
            docRef.collection("profile").document(title).set(data);
        });
        VBox box = new VBox(10, area, saveBtn);
        box.setStyle("-fx-background-color:#7bb0e9ff;");
        return new TitledPane(title, box);
    }

    private static TitledPane createAcademicsCard() {
        GridPane table = new GridPane();
        table.setPadding(new Insets(10));
        table.setHgap(10);
        table.setVgap(10);

        String[] headers = {"Year – Semester", "Aggregate CGPA", "Closed Backlogs", "Live Backlogs", "Marksheet"};
        for (int i = 0; i < headers.length; i++) {
            Label label = new Label(headers[i]);
            label.setStyle("-fx-font-weight: bold;");
            table.add(label, i, 0);
        }

        for (int i = 0; i < SEMESTERS.length; i++) {
            int rowIndex = i + 1;
            table.add(new Label(SEMESTERS[i]), 0, rowIndex);
            table.add(new TextField(CGPA_VALUES[i]), 1, rowIndex);
            table.add(new TextField(), 2, rowIndex);
            table.add(new TextField(), 3, rowIndex);
            table.add(new Label("N/A"), 4, rowIndex);
        }

        // Button editBtn = new Button("✎ Edit");
        // editBtn.setStyle("-fx-background-color: #6200ee; -fx-text-fill: white;");
        Button savebtn = new Button("Save");
        savebtn.setOnAction(e -> showAlert("Saved", "Academic details saved."));

        HBox buttonBox = new HBox(40, savebtn);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(10));

        VBox box = new VBox(10, table, buttonBox);
        box.setPadding(new Insets(10));
        box.setStyle("-fx-background-color: #7bb0e9ff; -fx-border-radius: 5; -fx-background-radius: 5;");

        return new TitledPane("Academic Details", box);
    }

    private static void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.show();
    }
}
