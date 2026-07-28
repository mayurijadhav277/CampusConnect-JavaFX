
package com.sairam;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Explorepage {

    public static Scene getExploreScene(Stage primaryStage) {

        TextField searchBar = new TextField();
        searchBar.setPromptText("Search for skills, internships, events...");
        searchBar.setPrefWidth(400);
        searchBar.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");
        HBox searchBox = new HBox(searchBar);
        searchBox.setAlignment(Pos.CENTER);

        // Section Title
        Label companySectionLabel = new Label("🔍 Explore Top Companies");
        companySectionLabel.setFont(Font.font("Arial", 18));
        companySectionLabel.setTextFill(Color.DARKBLUE);

        // --- Google Block ---
        Label googleName = new Label("Google");
        googleName.setFont(Font.font("Arial", 14));
        googleName.setStyle("-fx-font-weight: bold;");
        Image googleImage = new Image("/Assets/ggogle2.png");
        ImageView googleIcon = new ImageView(googleImage);
        googleIcon.setFitWidth(40);
        googleIcon.setFitHeight(40);
        Label googleDesc = new Label("Build products for billions using Android, ML, and Cloud.");
        googleDesc.setFont(Font.font(12));
        googleDesc.setTextFill(Color.GRAY);
        googleDesc.setWrapText(true);
        VBox googleBox = new VBox(8, googleIcon, googleName, googleDesc);
        googleBox.setAlignment(Pos.TOP_CENTER);
        googleBox.setPadding(new Insets(10));
        googleBox.setPrefWidth(220);
        googleBox.setStyle(
                "-fx-background-color: #ffffff;" +
                "-fx-border-color: #dcdcdc;" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 10;" +
                "-fx-background-radius: 10;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
        );

        // --- TCS Block ---
        Label tcsName = new Label("TCS");
        tcsName.setFont(Font.font("Arial", 14));
        tcsName.setStyle("-fx-font-weight: bold;");
        Image tcsImage = new Image("/Assets/tcs.png"); // Use correct image path
        ImageView tcsIcon = new ImageView(tcsImage);
        tcsIcon.setFitWidth(40);
        tcsIcon.setFitHeight(40);
        Label tcsDesc = new Label("Join as a Data Analyst or Developer in India's largest IT firm.");
        tcsDesc.setFont(Font.font(12));
        tcsDesc.setTextFill(Color.GRAY);
        tcsDesc.setWrapText(true);
        VBox tcsBox = new VBox(8, tcsIcon, tcsName, tcsDesc);
        tcsBox.setAlignment(Pos.TOP_CENTER);
        tcsBox.setPadding(new Insets(10));
        tcsBox.setPrefWidth(220);
        tcsBox.setStyle(
                "-fx-background-color: #ffffff;" +
                "-fx-border-color: #dcdcdc;" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 10;" +
                "-fx-background-radius: 10;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
        );

        // --- Amazon Block ---
        Label amazonName = new Label("Amazon");
        amazonName.setFont(Font.font("Arial", 14));
        amazonName.setStyle("-fx-font-weight: bold;");
        Image amazonImage = new Image("/Assets/amazon.png"); // Use correct image path
        ImageView amazonIcon = new ImageView(amazonImage);
        amazonIcon.setFitWidth(40);
        amazonIcon.setFitHeight(40);
        Label amazonDesc = new Label("Work on AWS, Alexa, and scalable backend systems.");
        amazonDesc.setFont(Font.font(12));
        amazonDesc.setTextFill(Color.GRAY);
        amazonDesc.setWrapText(true);
        VBox amazonBox = new VBox(8, amazonIcon, amazonName, amazonDesc);
        amazonBox.setAlignment(Pos.TOP_CENTER);
        amazonBox.setPadding(new Insets(10));
        amazonBox.setPrefWidth(220);
        amazonBox.setStyle(
                "-fx-background-color: #ffffff;" +
                "-fx-border-color: #dcdcdc;" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 10;" +
                "-fx-background-radius: 10;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
        );

        Label rockwellName = new Label("Rockwell Automation");
        rockwellName.setFont(Font.font("Arial", 14));
       rockwellName.setStyle("-fx-font-weight: bold;");

        Image rockwellImage = new Image("/Assets/rockweel.png"); // Make sure this file exists
        ImageView rockwellIcon = new ImageView(rockwellImage);
        rockwellIcon.setFitWidth(40);
          rockwellIcon.setFitHeight(40);

        Label rockwellDesc = new Label("Work on smart manufacturing, IIoT, and industrial automation solutions.");
        rockwellDesc.setFont(Font.font(12));
        rockwellDesc.setTextFill(Color.GRAY);
        rockwellDesc.setWrapText(true);

         VBox rockwellBox = new VBox(8, rockwellIcon, rockwellName, rockwellDesc);
        rockwellBox.setAlignment(Pos.TOP_CENTER);
        rockwellBox.setPadding(new Insets(10));
         rockwellBox.setPrefWidth(220);
       rockwellBox.setStyle(
        "-fx-background-color: #ffffff;" +
        "-fx-border-color: #dcdcdc;" +
        "-fx-border-width: 1;" +
        "-fx-border-radius: 10;" +
        "-fx-background-radius: 10;" +
        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"    
       );

       Label nvidiaName = new Label("NVIDIA");
        nvidiaName.setFont(Font.font("Arial", 14));
        nvidiaName.setStyle("-fx-font-weight: bold;");

        Image nvidiaImage = new Image("/Assets/nvidia.png"); // Ensure this image exists in your Assets folder
         ImageView nvidiaIcon = new ImageView(nvidiaImage);
        nvidiaIcon.setFitWidth(40);
        nvidiaIcon.setFitHeight(40);

          Label nvidiaDesc = new Label("Drive breakthroughs in AI, deep learning, and graphics computing.");
          nvidiaDesc.setFont(Font.font(12));
         nvidiaDesc.setTextFill(Color.GRAY);
          nvidiaDesc.setWrapText(true);

        VBox nvidiaBox = new VBox(8, nvidiaIcon, nvidiaName, nvidiaDesc);
        nvidiaBox.setAlignment(Pos.TOP_CENTER);
         nvidiaBox.setPadding(new Insets(10));
        nvidiaBox.setPrefWidth(220);
         nvidiaBox.setStyle(
        "-fx-background-color: #ffffff;" +
        "-fx-border-color: #dcdcdc;" +
        "-fx-border-width: 1;" +
        "-fx-border-radius: 10;" +
        "-fx-background-radius: 10;" +
        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
          );

        Label mahindraName = new Label("Tech Mahindra");
        mahindraName.setFont(Font.font("Arial", 14));
        mahindraName.setStyle("-fx-font-weight: bold;");

        Image mImage = new Image("/Assets/mahindra.png"); // Ensure this image exists in your Assets folder
         ImageView mIcon = new ImageView(mImage);
        mIcon.setFitWidth(40);
        mIcon.setFitHeight(40);

          Label mDesc = new Label("Deliver IT services and digital transformation in telecom, finance, and more.");
          mDesc.setFont(Font.font(12));
        mDesc.setTextFill(Color.GRAY);
          mDesc.setWrapText(true);

        VBox mahindraBox = new VBox(8, mIcon, mahindraName, mDesc);
       mahindraBox.setAlignment(Pos.TOP_CENTER);
       mahindraBox.setPadding(new Insets(10));
        mahindraBox.setPrefWidth(220);
         mahindraBox.setStyle(
        "-fx-background-color: #ffffff;" +
        "-fx-border-color: #dcdcdc;" +
        "-fx-border-width: 1;" +
        "-fx-border-radius: 10;" +
        "-fx-background-radius: 10;" +
        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
          );



        // HBox for all companies
        HBox companiesBox = new HBox(40, googleBox, tcsBox, amazonBox, rockwellBox, nvidiaBox,mahindraBox);
        companiesBox.setPadding(new Insets(10));
        companiesBox.setAlignment(Pos.CENTER_LEFT);ScrollPane scrollPane = new ScrollPane(companiesBox);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER); 
         scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);     
        scrollPane.setFitToHeight(true);
        scrollPane.setPannable(true); 
         scrollPane.setStyle("-fx-background-color: transparent;"); 


         Label title1 = new Label("Software Intern");
title1.setFont(Font.font("Arial", FontWeight.BOLD, 14));

Label desc1 = new Label("at a top tech company");
desc1.setFont(Font.font("Arial", 12));
desc1.setTextFill(Color.GRAY);

// Logo
Image img1 = new Image("/Assets/intern1.png"); // Replace with your own image
ImageView icon1 = new ImageView(img1);
icon1.setFitWidth(40);
icon1.setFitHeight(40);

// Button
Button btn1 = new Button("Apply Now");
btn1.setStyle("-fx-background-color: #007BFF; -fx-text-fill: white;");
btn1.setCursor(Cursor.HAND);

// VBox
VBox vb1 = new VBox(8, icon1, title1, desc1, btn1);
vb1.setAlignment(Pos.CENTER);
vb1.setPadding(new Insets(10));
vb1.setPrefWidth(220);
vb1.setStyle(
    "-fx-background-color: #ffffff;" +
    "-fx-border-color: #dcdcdc;" +
    "-fx-border-width: 1;" +
    "-fx-border-radius: 10;" +
    "-fx-background-radius: 10;" +
    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
);

// vb2
Label title2 = new Label("Data Analyst Intern");
title2.setFont(Font.font("Arial", FontWeight.BOLD, 14));

Label desc2 = new Label("Work on real-time analytics projects");
desc2.setFont(Font.font("Arial", 12));
desc2.setTextFill(Color.GRAY);

Image img2 = new Image("/Assets/intern2.png");  // Replace with actual path
ImageView icon2 = new ImageView(img2);
icon2.setFitWidth(40);
icon2.setFitHeight(40);

Button btn2 = new Button("Apply Now");
btn2.setStyle("-fx-background-color: #007BFF; -fx-text-fill: white;");
btn2.setCursor(Cursor.HAND);

VBox vb2 = new VBox(8, icon2, title2, desc2, btn2);
vb2.setAlignment(Pos.CENTER);
vb2.setPadding(new Insets(10));
vb2.setPrefWidth(220);
vb2.setStyle(
    "-fx-background-color: #ffffff;" +
    "-fx-border-color: #dcdcdc;" +
    "-fx-border-width: 1;" +
    "-fx-border-radius: 10;" +
    "-fx-background-radius: 10;" +
    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
);

// vb3
Label title3 = new Label("AI/ML Intern");
title3.setFont(Font.font("Arial", FontWeight.BOLD, 14));

Label desc3 = new Label("Build smart models using Python and TensorFlow");
desc3.setFont(Font.font("Arial", 12));
desc3.setTextFill(Color.GRAY);

Image img3 = new Image("/Assets/intern3.png");
ImageView icon3 = new ImageView(img3);
icon3.setFitWidth(40);
icon3.setFitHeight(40);

Button btn3 = new Button("Apply Now");
btn3.setStyle("-fx-background-color: #007BFF; -fx-text-fill: white;");
btn3.setCursor(Cursor.HAND);

VBox vb3 = new VBox(8, icon3, title3, desc3, btn3);
vb3.setAlignment(Pos.CENTER);
vb3.setPadding(new Insets(10));
vb3.setPrefWidth(220);
vb3.setStyle(
    "-fx-background-color: #ffffff;" +
    "-fx-border-color: #dcdcdc;" +
    "-fx-border-width: 1;" +
    "-fx-border-radius: 10;" +
    "-fx-background-radius: 10;" +
    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
);

// vb4
Label title4 = new Label("Web Development Intern");
title4.setFont(Font.font("Arial", FontWeight.BOLD, 14));

Label desc4 = new Label("Work on responsive websites with HTML/CSS/JS");
desc4.setFont(Font.font("Arial", 12));
desc4.setTextFill(Color.GRAY);

Image img4 = new Image("/Assets/intern4.png");
ImageView icon4 = new ImageView(img4);
icon4.setFitWidth(40);
icon4.setFitHeight(40);

Button btn4 = new Button("Apply Now");
btn4.setStyle("-fx-background-color: #007BFF; -fx-text-fill: white;");
btn4.setCursor(Cursor.HAND);

VBox vb4 = new VBox(8, icon4, title4, desc4, btn4);
vb4.setAlignment(Pos.CENTER);
vb4.setPadding(new Insets(10));
vb4.setPrefWidth(220);
vb4.setStyle(
    "-fx-background-color: #ffffff;" +
    "-fx-border-color: #dcdcdc;" +
    "-fx-border-width: 1;" +
    "-fx-border-radius: 10;" +
    "-fx-background-radius: 10;" +
    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
     );

     //vb5
     Label title5 = new Label("Embedded Systems DRDO");
title5.setFont(Font.font("Arial", FontWeight.BOLD, 14));

Label desc5 = new Label("Work on advanced robotics, IoT, and military-grade tech systems.");
desc5.setFont(Font.font("Arial", 12));
desc5.setTextFill(Color.GRAY);

Image img5 = new Image("/Assets/drdo.png");
ImageView icon5 = new ImageView(img5);
icon5.setFitWidth(40);
icon5.setFitHeight(40);

Button btn5 = new Button("Apply Now");
btn5.setStyle("-fx-background-color: #007BFF; -fx-text-fill: white;");
btn5.setCursor(Cursor.HAND);

VBox vb5 = new VBox(8, icon5, title5, desc5, btn5);
vb5.setAlignment(Pos.CENTER);
vb5.setPadding(new Insets(10));
vb5.setPrefWidth(220);
vb5.setStyle(
    "-fx-background-color: #ffffff;" +
    "-fx-border-color: #dcdcdc;" +
    "-fx-border-width: 1;" +
    "-fx-border-radius: 10;" +
    "-fx-background-radius: 10;" +
    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
     );


     //vb6
     Label title6 = new Label("ISRO Internship – Space Tech");
title6.setFont(Font.font("Arial", FontWeight.BOLD, 14));

Label desc6 = new Label("Work on advanced robotics, IoT, and military-grade tech systems.");
desc6.setFont(Font.font("Arial", 12));
desc6.setTextFill(Color.GRAY);

Image img6 = new Image("/Assets/intern5.png");
ImageView icon6 = new ImageView(img6);
icon6.setFitWidth(40);
icon6.setFitHeight(40);

Button btn6 = new Button("Apply Now");
btn6.setStyle("-fx-background-color: #007BFF; -fx-text-fill: white;");
btn6.setCursor(Cursor.HAND);

VBox vb6 = new VBox(8, icon6, title6, desc6, btn6);
vb6.setAlignment(Pos.CENTER);
vb6.setPadding(new Insets(10));
vb6.setPrefWidth(220);
vb6.setStyle(
    "-fx-background-color: #ffffff;" +
    "-fx-border-color: #dcdcdc;" +
    "-fx-border-width: 1;" +
    "-fx-border-radius: 10;" +
    "-fx-background-radius: 10;" +
    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
     );


     //vb7
     Label title7 = new Label("DIAT Internship");
title7.setFont(Font.font("Arial", FontWeight.BOLD, 14));

Label desc7 = new Label("Contribute to defense innovations in AI, robotics, and missile systems.");
desc6.setFont(Font.font("Arial", 12));
desc6.setTextFill(Color.GRAY);

Image img7 = new Image("/Assets/diatintern.png");
ImageView icon7 = new ImageView(img7);
icon7.setFitWidth(40);
icon7.setFitHeight(40);

Button btn7 = new Button("Apply Now");
btn7.setStyle("-fx-background-color: #007BFF; -fx-text-fill: white;");
btn7.setCursor(Cursor.HAND);

VBox vb7 = new VBox(8, icon7, title7, desc7, btn7);
vb7.setAlignment(Pos.CENTER);
vb7.setPadding(new Insets(10));
vb7.setPrefWidth(220);
vb7.setStyle(
    "-fx-background-color: #ffffff;" +
    "-fx-border-color: #dcdcdc;" +
    "-fx-border-width: 1;" +
    "-fx-border-radius: 10;" +
    "-fx-background-radius: 10;" +
    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
     );

     
     




     Label internshipSectionLabel = new Label("💼 Popular Internships");
internshipSectionLabel.setFont(Font.font("Arial", 18));
internshipSectionLabel.setTextFill(Color.DARKBLUE);

// Internships HBox + Scroll
HBox internBox = new HBox(20, vb1, vb2, vb3, vb4,vb5,vb6,vb7);
internBox.setPadding(new Insets(10));
internBox.setAlignment(Pos.CENTER_LEFT);

ScrollPane internScrollPane = new ScrollPane(internBox);
internScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
internScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
internScrollPane.setFitToHeight(true);
internScrollPane.setPannable(true);
internScrollPane.setStyle("-fx-background-color: transparent;");



Label alumniHeading = new Label("\uD83D\uDC65 Alumni Success Stories");
alumniHeading.setFont(Font.font("Arial", FontWeight.BOLD, 16));
alumniHeading.setTextFill(Color.DARKBLUE);
alumniHeading.setPadding(new Insets(20, 0, 10, 0));
alumniHeading.setAlignment(Pos.CENTER);


// Example for Riya Sharma
Image alumniImage = new Image("/Assets/rahul.png"); // optional
ImageView alumniIcon = new ImageView(alumniImage);
alumniIcon.setFitHeight(40);
alumniIcon.setFitWidth(40);

Label alumniName = new Label("Rahul Lakhnpal – DRDO Intern");
alumniName.setFont(Font.font("Arial", FontWeight.BOLD, 13));

Label alumniReview = new Label("\"Thanks to CampusConnect, I found the DRDO Embedded Systems internship. It gave me core hands-on experience and helped me land a full-time research role after graduation.\"");
alumniReview.setFont(Font.font("Arial", 12));
alumniReview.setWrapText(true);
alumniReview.setTextFill(Color.GRAY);

VBox alumniCard1 = new VBox(8, alumniIcon, alumniName, alumniReview);
alumniCard1.setAlignment(Pos.TOP_CENTER);
alumniCard1.setPadding(new Insets(10));
alumniCard1.setPrefWidth(220);
alumniCard1.setStyle(
    "-fx-background-color: #ffffff;" +
    "-fx-border-color: #dcdcdc;" +
    "-fx-border-width: 1;" +
    "-fx-border-radius: 10;" +
    "-fx-background-radius: 10;" +
    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
);
Image alumniImage2 = new Image("/Assets/user1.png"); // optional
ImageView alumniIcon2 = new ImageView(alumniImage2);
alumniIcon2.setFitHeight(40);
alumniIcon2.setFitWidth(40);

Label alumniName2 = new Label("Ankit Verma – IBM Intern");
alumniName2.setFont(Font.font("Arial", FontWeight.BOLD, 13));

Label alumniReview2 = new Label("\"CampusConnect helped me connect with IBM’s backend team. I completed a cloud-based internship and later received a pre-placement offer.\"");
alumniReview2.setFont(Font.font("Arial", 12));
alumniReview2.setWrapText(true);
alumniReview2.setTextFill(Color.GRAY);

VBox alumniCard2 = new VBox(8, alumniIcon2, alumniName2, alumniReview2);
alumniCard2.setAlignment(Pos.TOP_CENTER);
alumniCard2.setPadding(new Insets(10));
alumniCard2.setPrefWidth(220);
alumniCard2.setStyle(
    "-fx-background-color: #ffffff;" +
    "-fx-border-color: #dcdcdc;" +
    "-fx-border-width: 1;" +
    "-fx-border-radius: 10;" +
    "-fx-background-radius: 10;" +
    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
);
Image alumniImage3 = new Image("/Assets//user4.png");
ImageView alumniIcon3 = new ImageView(alumniImage3);
alumniIcon3.setFitHeight(40);
alumniIcon3.setFitWidth(40);

Label alumniName3 = new Label("Sneha Kulkarni – Barclays Intern");
alumniName3.setFont(Font.font("Arial", FontWeight.BOLD, 13));

Label alumniReview3 = new Label("\"I discovered Barclays' analytics internship here. The project on financial models helped me boost my portfolio and confidence.\"");
alumniReview3.setFont(Font.font("Arial", 12));
alumniReview3.setWrapText(true);
alumniReview3.setTextFill(Color.GRAY);

VBox alumniCard3 = new VBox(8, alumniIcon3, alumniName3, alumniReview3);
alumniCard3.setAlignment(Pos.TOP_CENTER);
alumniCard3.setPadding(new Insets(10));
alumniCard3.setPrefWidth(220);
alumniCard3.setStyle(
    "-fx-background-color: #ffffff;" +
    "-fx-border-color: #dcdcdc;" +
    "-fx-border-width: 1;" +
    "-fx-border-radius: 10;" +
    "-fx-background-radius: 10;" +
    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
);
Image alumniImage4 = new Image("/Assets/user3.png");
ImageView alumniIcon4 = new ImageView(alumniImage4);
alumniIcon4.setFitHeight(40);
alumniIcon4.setFitWidth(40);

Label alumniName4 = new Label("Rahul Mehta – L&T ML Intern");
alumniName4.setFont(Font.font("Arial", FontWeight.BOLD, 13));

Label alumniReview4 = new Label("\"The L&T Machine Learning internship I found through this platform aligned perfectly with my interests. It also led to my first conference paper.\"");
alumniReview4.setFont(Font.font("Arial", 12));
alumniReview4.setWrapText(true);
alumniReview4.setTextFill(Color.GRAY);

VBox alumniCard4 = new VBox(8, alumniIcon4, alumniName4, alumniReview4);
alumniCard4.setAlignment(Pos.TOP_CENTER);
alumniCard4.setPadding(new Insets(10));
alumniCard4.setPrefWidth(220);
alumniCard4.setStyle(
    "-fx-background-color: #ffffff;" +
    "-fx-border-color: #dcdcdc;" +
    "-fx-border-width: 1;" +
    "-fx-border-radius: 10;" +
    "-fx-background-radius: 10;" +
    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
);
Image alumniImage5 = new Image("/Assets/user2.png");
ImageView alumniIcon5 = new ImageView(alumniImage5);
alumniIcon5.setFitHeight(40);
alumniIcon5.setFitWidth(40);

Label alumniName5 = new Label("Priyansh Iyer – ISRO Intern");
alumniName5.setFont(Font.font("Arial", FontWeight.BOLD, 13));

Label alumniReview5 = new Label("\"Through CampusConnect, I joined ISRO’s embedded systems internship. The experience was transformative and paved my path into avionics research.\"");
alumniReview5.setFont(Font.font("Arial", 12));
alumniReview5.setWrapText(true);
alumniReview5.setTextFill(Color.GRAY);

VBox alumniCard5 = new VBox(8, alumniIcon5, alumniName5, alumniReview5);
alumniCard5.setAlignment(Pos.TOP_CENTER);
alumniCard5.setPadding(new Insets(10));
alumniCard5.setPrefWidth(220);
alumniCard5.setStyle(
    "-fx-background-color: #ffffff;" +
    "-fx-border-color: #dcdcdc;" +
    "-fx-border-width: 1;" +
    "-fx-border-radius: 10;" +
    "-fx-background-radius: 10;" +
    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
);
Image alumniImage6 = new Image("/Assets/user1.png"); // Update with your image
ImageView alumniIcon6 = new ImageView(alumniImage6);
alumniIcon6.setFitHeight(40);
alumniIcon6.setFitWidth(40);

Label alumniName6 = new Label("Kunal Kulkarni – NVIDIA Intern");
alumniName6.setFont(Font.font("Arial", FontWeight.BOLD, 13));

Label alumniReview6 = new Label("\"CampusConnect helped me get an internship at NVIDIA. It was a game-changer for my deep learning career path.\"");
alumniReview6.setFont(Font.font("Arial", 12));
alumniReview6.setWrapText(true);
alumniReview6.setTextFill(Color.GRAY);

VBox alumniCard6 = new VBox(8, alumniIcon6, alumniName6, alumniReview6);
alumniCard6.setAlignment(Pos.TOP_CENTER);
alumniCard6.setPadding(new Insets(10));
alumniCard6.setPrefWidth(220);
alumniCard6.setStyle(
    "-fx-background-color: #ffffff;" +
    "-fx-border-color: #dcdcdc;" +
    "-fx-border-width: 1;" +
    "-fx-border-radius: 10;" +
    "-fx-background-radius: 10;" +
    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.3, 0, 2);"
);





        HBox alumniBox = new HBox(20, alumniCard1,alumniCard2,alumniCard3,alumniCard4,alumniCard5,alumniCard6);
        alumniBox.setPadding(new Insets(10));
         alumniBox.setAlignment(Pos.CENTER_LEFT);

         Button backButton = new Button("Home");
backButton.setStyle("-fx-font-size: 14px; -fx-background-color: #1976D2; -fx-text-fill: white;");
backButton.setOnAction(e -> {
    Scene homeScene = Homepage.getHomeScene(primaryStage,Homepage.userDetails);
    primaryStage.setScene(homeScene);
});



        VBox vb = new VBox(20, searchBox, companySectionLabel, scrollPane,internshipSectionLabel, internScrollPane,alumniHeading, alumniBox,backButton);
        vb.setPadding(new Insets(20));
        vb.setAlignment(Pos.TOP_CENTER);
        vb.setStyle("-fx-background-color: linear-gradient(to bottom, #ffffff, #e8e8e8);");


        


        Scene scene = new Scene(vb, 1533, 800);
        primaryStage.setTitle("Explore Page");
        primaryStage.setScene(scene);
        primaryStage.show();
        primaryStage.setFullScreen(true);
        return scene;
    }

   
}


