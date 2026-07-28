package com.sairam;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
//
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

public class Notes  {

    private static Map<String, List<NoteData>> categorizedNotes = new LinkedHashMap<>();
    private static VBox allSectionsVBox;

    
    public static Scene getNotesScene(Stage primaryStage) {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle(  "-fx-background-color: linear-gradient(to bottom right, #7b61ff, #48b1f3);" +
    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0.3, 0, 3);"
);


        TextField searchField = new TextField();
        searchField.setPromptText("Search by title or author...");
        searchField.setPrefWidth(250);
        searchField.setStyle("-fx-background-color: #1e1e1e; -fx-text-fill: white; -fx-prompt-text-fill: #bbbbbb; -fx-border-color: #444444;");

        allSectionsVBox = new VBox(20);
        allSectionsVBox.setPadding(new Insets(10));

        ScrollPane mainScrollPane = new ScrollPane(allSectionsVBox);
        mainScrollPane.setFitToWidth(true);
        mainScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        mainScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        mainScrollPane.setStyle("-fx-background-color: transparent; -fx-background-insets: 0; -fx-padding: 0; -fx-background: transparent;");

        seedNotes();
        updateDisplayedNotes("");

        searchField.textProperty().addListener((obs, oldVal, newVal) -> updateDisplayedNotes(newVal));

        root.getChildren().addAll(searchField, mainScrollPane);
        Button backButton = new Button(" Home");
backButton.setStyle("-fx-background-color: #eaebf4fa; -fx-text-fill: blue; -fx-font-weight: bold;");
backButton.setOnAction(e -> {
    // Navigate back to homepage
    Scene homepageScene = Homepage.getHomepageScene(primaryStage);  // Use your existing method
    primaryStage.setScene(homepageScene);
});
root.getChildren().add(backButton);


        Scene scene = new Scene(root, 1533, 800);
        primaryStage.setTitle("Notes Marketplace");
       primaryStage.setScene(scene);
        primaryStage.show();
        return scene;
    }

    private static void seedNotes() {
        categorizedNotes.put("C", Arrays.asList(
                new NoteData("Pointers in C", "Sunti Desal"),
                new NoteData("C Basics", "Adril Kumar"),
                new NoteData("C Functions", "Neha Rao"),
                new NoteData("C Arrays", "Kunal Verma"),
                new NoteData("C Structures", "Priya Joshi"),
                new NoteData("Bit Manipulation", "Sandeep Roy"),
                new NoteData("Recursion in C", "Ishita Jain"),
                new NoteData("Dynamic Memory", "Nilesh Bhatt"),
                new NoteData("C Debugging Tips", "Zoya Pathan"),
                new NoteData("Header Files and Preprocessors", "Anuja Shetty"),
                new NoteData("File Handling in C", "Vikas Sharma")
        ));
        categorizedNotes.put("C++", Arrays.asList(
                new NoteData("STL Notes", "Vie am Reddy"),
                new NoteData("Object-Oriented C++", "Ravi Singh"),
                new NoteData("Inheritance in C++", "Raj Patel"),
                new NoteData("Polymorphism", "Sneha Iyer"),
                new NoteData("Templates in C++", "Deepak Mehra"),
                new NoteData("Operator Overloading", "Sameer Joshi"),
                new NoteData("Virtual Functions", "Riya Dange"),
                new NoteData("File I/O in C++", "Manoj Pawar"),
                new NoteData("C++ Best Practices", "Fatima Shaikh"),
                new NoteData("Pointers and References", "Reema Kale"),
                new NoteData("C++11 New Features", "Hemant Goyal")
        ));
        categorizedNotes.put("Java", Arrays.asList(
                new NoteData("JavaFX Guide", "Maya Nair"),
                new NoteData("Core Java Notes", "Akhil Rao"),
                new NoteData("Multithreading in Java", "Anita Deshmukh"),
                new NoteData("Collections Framework", "Soham Jadhav"),
                new NoteData("Java OOP Principles", "Ritika Shah"),
                new NoteData("Java Lambda Expressions", "Rajeev Shukla"),
                new NoteData("Spring Boot Basics", "Smita More"),
                new NoteData("Java Design Patterns", "Yogita Chavan"),
                new NoteData("Java Streams API", "Abhinav Dixit"),
                new NoteData("Exception Handling", "Rohit Mishra"),
                new NoteData("Interfaces and Abstract Classes", "Kriti Bansal")
        ));
    }

    private static void updateDisplayedNotes(String filter) {
        allSectionsVBox.getChildren().clear();

        for (String category : categorizedNotes.keySet()) {
            Label sectionTitle = new Label(category + " Notes");
            sectionTitle.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 20));
            sectionTitle.setTextFill(Color.web(category.equals("C") ? "#FF7043" : category.equals("C++") ? "#26A69A" : "#AB47BC"));

            HBox notesRow = new HBox(20);
            notesRow.setPadding(new Insets(10));

            ScrollPane rowScroll = new ScrollPane(notesRow);
            rowScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
            rowScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
            rowScroll.setStyle("-fx-background-color: transparent; -fx-background-insets: 0; -fx-padding: 0; -fx-background: transparent;");
            rowScroll.setPrefHeight(260);
            rowScroll.setFitToHeight(true);

            for (NoteData note : categorizedNotes.get(category)) {
                if (note.getTitle().toLowerCase().contains(filter.toLowerCase()) ||
                        note.getAuthor().toLowerCase().contains(filter.toLowerCase())) {
                    notesRow.getChildren().add(createNoteCard(note.getTitle(), note.getAuthor(), category));
                }
            }

            if (!notesRow.getChildren().isEmpty()) {
                VBox section = new VBox(10, sectionTitle, rowScroll);
                allSectionsVBox.getChildren().add(section);
            }
        }
    }

    private static VBox createNoteCard(String title, String author, String category) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(12));
        card.setPrefSize(240, 220);
        card.setAlignment(Pos.TOP_LEFT);
        card.setStyle("-fx-background-color: #2b2b2b; -fx-border-color: #555555; -fx-border-radius: 10; -fx-background-radius: 10;");

        DropShadow shadow = new DropShadow();
        card.setOnMouseEntered(e -> {
            card.setEffect(shadow);
            card.setScaleX(1.03);
            card.setScaleY(1.03);
        });
        card.setOnMouseExited(e -> {
            card.setEffect(null);
            card.setScaleX(1.0);
            card.setScaleY(1.0);
        });

        card.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> showNoteDetailsPopup(title, author));

        String fileName = switch (category) {
    case "C" -> "c.png";
    case "C++" -> "cpp.png";
    case "Java" -> "java.png";
    default -> "default.png";
};

String imagePath = "Assets/" + fileName; // No leading slash
Image image = new Image(imagePath, 40, 40, true, true); // handles scaling
ImageView icon = new ImageView(image);



        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        titleLabel.setWrapText(true);
        titleLabel.setTextFill(Color.web("#ffffff"));

        Label authorLabel = new Label("By: " + author);
        authorLabel.setFont(Font.font("Arial", 12));
        authorLabel.setTextFill(Color.web("#cccccc"));

        Button downloadButton = new Button("Download");
        downloadButton.setStyle("-fx-background-color: #03A9F4; -fx-text-fill: white; -fx-background-radius: 5;");
        downloadButton.setFont(Font.font("Arial", 11));
        downloadButton.setOnAction(e -> simulateDownload(title));

        VBox.setMargin(downloadButton, new Insets(5, 0, 0, 0));
        card.getChildren().addAll(icon, titleLabel, authorLabel, downloadButton);
        return card;
    }

    private static void simulateDownload(String title) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Note File");
        fileChooser.setInitialFileName(title.replaceAll("\s+", "_") + ".txt");
        File file = fileChooser.showSaveDialog(null);

        if (file != null) {
            try (FileWriter writer = new FileWriter(file)) {
                writer.write("Sample content for: " + title);
                showAlert("Download Success", "Note downloaded successfully!");
            } catch (IOException e) {
                showAlert("Error", "Failed to download note.");
            }
        }
    }

    private static void showNoteDetailsPopup(String title, String author) {
        Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("Note Details");

        VBox content = new VBox(10);
        content.setPadding(new Insets(20));
        content.setAlignment(Pos.CENTER_LEFT);
        content.setStyle("-fx-background-color: #1f1f1f;");

        Label titleLabel = new Label("\uD83D\uDCDA " + title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        titleLabel.setTextFill(Color.web("#ffffff"));

        Label authorLabel = new Label("\uD83D\uDC64 Author: " + author);
        authorLabel.setFont(Font.font("Arial", 13));
        authorLabel.setTextFill(Color.web("#cccccc"));

        Button closeBtn = new Button("Close");
        closeBtn.setOnAction(e -> popup.close());

        content.getChildren().addAll(titleLabel, authorLabel, closeBtn);

        Scene popupScene = new Scene(content, 280, 150);
        popup.setScene(popupScene);
        popup.showAndWait();
    }

    private static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    static class NoteData {
        private final String title;
        private final String author;

        public NoteData(String title, String author) {
            this.title = title;
            this.author = author;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }
    }

    

    
}  