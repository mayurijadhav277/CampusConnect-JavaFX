
package com.sairam;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Aboutpage {

    public static Scene getAboutScene(Stage primaryStage) {
        VBox mainContainer = new VBox(40);
        mainContainer.setPadding(new Insets(30));
        mainContainer.setStyle("-fx-background-color: #2196f3;");

        // Header
        Label header = new Label("Get a Chance to Know About Us and Relive Our Journey");
        header.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        header.setTextFill(Color.WHITE);

        Label subHeader = new Label("                    Meet our dynamic team and discover the roadmap as we show you how we work.");
        subHeader.setFont(Font.font("Arial", 16));
        subHeader.setTextFill(Color.web("#e3f2fd"));
        subHeader.setWrapText(true);
        subHeader.setMaxWidth(700);

        HBox placeholderImages = new HBox(15);
        placeholderImages.setAlignment(Pos.CENTER);
        String[] imagePaths = {
            "https://img.freepik.com/premium-photo/group-multiethnic-business-people-working-together-project-while-sitting-modern-office_673498-156.jpg?w=1480", 
            "https://shit.management/content/images/2019/07/team_work.jpg",
            "https://thumbs.dreamstime.com/b/best-team-working-project-well-done-determined-experienced-ecologist-working-project-holding-hands-132258663.jpg",
            "https://img.freepik.com/premium-photo/meeting-business-people-team-work-project-plan-office-strategy-corporate-professional-concept_35675-1494.jpg"
        };

        for (String path : imagePaths) {
            Image img = new Image(path, 150, 100, false, true);  // width, height, preserveRatio, smooth
            ImageView imageView = new ImageView(img);
            imageView.setFitWidth(150);
            imageView.setFitHeight(100);
            imageView.setStyle("-fx-effect: dropshadow(gaussian, #90caf9, 5, 0.5, 2, 2); -fx-border-radius: 5; -fx-background-radius: 5;");
            placeholderImages.getChildren().add(imageView);
        }
      

        VBox headerSection = new VBox(15, header, subHeader, placeholderImages);
        headerSection.setAlignment(Pos.CENTER);

        // Why Section
        VBox whySection = createSection("Why CampusConnect...?",
                "Students today face difficulty gaining visibility, mentorship, and career guidance. " +
                        "Recruiters are unable to judge student potential from resumes alone. " +
                        "CampusConnect bridges this gap with real project showcases, alumni blogs, and recruiter tools.");

        // Platform Modules
        Label modulesTitle = createTitle("Explore Our Platform Modules");

        String[][] modules = {
                {"Student Projects", "Students upload their resume, projects"},
                {"Courses" , "Students can access structured content to enhance learning."},
                {"Recruiter Dashboard", "HRs discover students based on skills, project, and portfolios"},
                {"Notes Marketplace", "Academic content like notes, guides, and past papers"}
        };

        VBox moduleCards = new VBox(15);
        for (String[] mod : modules) {
            VBox card = new VBox(5);
            Label title = new Label(mod[0]);
            title.setFont(Font.font("Arial", FontWeight.BOLD, 16));
            title.setTextFill(Color.web("#0d47a1"));

            Label desc = new Label(mod[1]);
            desc.setFont(Font.font("Arial", 14));
            desc.setWrapText(true);
            desc.setMaxWidth(700);
            desc.setTextFill(Color.BLACK);

            card.getChildren().addAll(title, desc);
            card.setPadding(new Insets(10));
            card.setStyle("-fx-background-color: #ffffff; -fx-border-color: #cfd8dc; -fx-border-radius: 6; -fx-background-radius: 6;");
            moduleCards.getChildren().add(card);
        }

        VBox moduleSection = new VBox(20, modulesTitle, moduleCards);
        moduleSection.setAlignment(Pos.CENTER);

        // Values Section
        VBox valuesSection = new VBox(15);
        valuesSection.setAlignment(Pos.CENTER_LEFT);
        Label valuesTitle = createTitle("   About Our Values");

        Label valuesDesc = new Label("We prioritize quality over quantity. Our approach is to focus on each client's project with dedication, ensuring exceptional results.");
        valuesDesc.setFont(Font.font("Arial", 14));
        valuesDesc.setWrapText(true);
        valuesDesc.setMaxWidth(700);
        valuesDesc.setTextFill(Color.WHITE);

        String[] valueItems = {
                "• Learning\nOur team consistently seeks to expand their knowledge and skills.",
                "• Teamwork\nOur members collaborate closely to achieve excellence.",
                "• Integrity\nWe value honesty, transparency, and accountability.",
                "• Commitment\nWe are committed to our mission and clients’ success.",
                "• Practice\nWe believe practice leads to expertise and timely delivery."
        };

        VBox valueList = new VBox(10);
        for (String val : valueItems) {
            String[] parts = val.split("\n");
            Label valTitle = new Label(parts[0]);
            valTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
            valTitle.setTextFill(Color.WHITE);

            Label valDesc = new Label(parts[1]);
            valDesc.setFont(Font.font("Arial", 14));
            valDesc.setWrapText(true);
            valDesc.setMaxWidth(700);
            valDesc.setTextFill(Color.web("#e3f2fd"));

            VBox valBox = new VBox(5, valTitle, valDesc);
            valueList.getChildren().add(valBox);
        }

        valuesSection.getChildren().addAll(valuesTitle, valuesDesc, valueList);

        // Goal Section
        VBox goalSection = createSection("Our Goal Statement",
                "CampusConnect aims to empower students by providing a platform to showcase their skills, projects, and achievements. We bridge the gap between students, alumni, and recruiters through meaningful digital interactions.");

        // Join Timeline
        Label joinTitle = createTitle("Come Join Us in Our Journey to Growth and Betterment");
        HBox yearsBox = new HBox(20);
        yearsBox.setAlignment(Pos.CENTER);
        for (String year : new String[]{"2025-26"}) {
            Label yearLabel = new Label(year);
            yearLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
            yearLabel.setTextFill(Color.WHITE);
            yearsBox.getChildren().add(yearLabel);
        }
        VBox joinSection = new VBox(15, joinTitle, yearsBox);
        joinSection.setAlignment(Pos.CENTER);

        // guide

        Label lb = new Label("Our Motivation");
        lb.setFont(Font.font("Segoe UI", FontWeight.BOLD, 30));
        lb.setStyle("-fx-text-fill: #eeeff5ff;");

        Image sir = new Image("/Assets/sir.png");
        ImageView imgvs = new ImageView(sir);
        
        VBox guide = new VBox(imgvs);

        guide.setAlignment(Pos.CENTER);
        guide.prefHeight(25);
        guide.prefWidth(25);


        Text tx = new Text("Prof. Shashi Bagal");
        tx.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        tx.setStyle("-fx-text-fill: #eeeff5ff;");
        
        VBox vb1 = new VBox(10, lb,guide,tx);
        vb1.setAlignment(Pos.CENTER);

        //mentor

        Label mentorLabel = new Label("Our Mentor");
        mentorLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        mentorLabel.setStyle("-fx-text-fill: #eeeff5ff;");
        
        Text mentorText = new Text("Dhanashree Deshmukh");
        mentorText.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        mentorText.setStyle("-fx-text-fill: #eeeff5ff;");

        Text mentorDesc = new Text("A guiding light in every step — thank you, Mentor.");
        mentorDesc.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 16));  
        mentorDesc.setStyle("-fx-text-fill: #eeeff5ff;"); 

        VBox mentorBox = new VBox(mentorLabel, mentorText, mentorDesc);
        mentorBox.setAlignment(Pos.CENTER);
        mentorBox.setSpacing(10);
        
        // Team Section
        Label execTitle = createTitle("Meet Our Inspiring Team Behind CampusConnect");
        VBox execSection = new VBox(15);
        execSection.setAlignment(Pos.CENTER);
        execSection.getChildren().add(execTitle);

        String[][] members = {
                {"Yashasvi Mahadule", "Contributed to module planning, UI consistency, and testing."},
                {"Jiya Patel", "Led UI/UX design with a clean and minimal approach."},
                {"Sairam Pardeshi", "Implemented backend logic and JavaFX integration."},
                {"Sudarshan Patil", "Handled dynamic UI, charts, and modern transitions."}
        };

        for (String[] m : members) {
            Label name = new Label(m[0]);
            name.setFont(Font.font("Arial", FontWeight.BOLD, 16));
            name.setTextFill(Color.WHITE);
            Label desc = new Label(m[1]);
            desc.setFont(Font.font("Arial", 14));
            desc.setWrapText(true);
            desc.setMaxWidth(700);
            desc.setTextFill(Color.web("#e3f2fd"));

            VBox profileBox = new VBox(5, name, desc);
            execSection.getChildren().add(profileBox);
        }

        // Footer Section
        VBox footerSection = new VBox(10);
        footerSection.setStyle("-fx-background-color:#2196f3;");
        footerSection.setPadding(new Insets(20));
        footerSection.setAlignment(Pos.CENTER);

        Label contact = new Label("Contact: +91 9307842218 / 8530623575 / 9860555330 / 9028294320");
        contact.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        contact.setTextFill(Color.web("#bbdefb"));

        Label email = new Label("campusconnect@gmail.com");
        email.setFont(Font.font("Arial", 13));
        email.setTextFill(Color.web("#bbdefb"));

        HBox socialIcons = new HBox(15);
        socialIcons.setAlignment(Pos.CENTER);
        for (String platform : new String[]{"YouTube", "Instagram", "LinkedIn", "WhatsApp"}) {
            Label icon = new Label(platform);
            icon.setStyle("-fx-background-color: #333; -fx-text-fill: white; -fx-padding: 6 12; -fx-background-radius: 66;");
            socialIcons.getChildren().add(icon);
        }

        Button homebtn = new Button("Home");
        homebtn.setStyle(
                "-fx-background-color: WHITE;" +
                        "-fx-padding: 10 20;" +
                        "-fx-background-radius: 25;" +
                        "-fx-border-radius: 25;" +
                        "-fx-border-color: white;" +
                        "-fx-border-width: 1;" +
                        "-fx-font-weight: bold;"
        );
        homebtn.setOnAction(e -> {
            Scene homeScene = Homepage.getHomeScene(primaryStage,Homepage.userDetails);
            primaryStage.setScene(homeScene);
        });

        Label copyright = new Label("©2025 CampusConnect®");
        copyright.setFont(Font.font("Arial", 12));
        copyright.setTextFill(Color.LIGHTGRAY);

        footerSection.getChildren().addAll(new Separator(), contact, email, socialIcons, homebtn, copyright);

        mainContainer.getChildren().addAll(
                headerSection,
                new Separator(),
                whySection,
                new Separator(),
                moduleSection,
                new Separator(),
                valuesSection,
                new Separator(),
                goalSection,
                new Separator(),
                joinSection,
                new Separator(),
                vb1,
                new Separator(),
                mentorBox,
                new Separator(),
                execSection,
                new Separator(),
                footerSection
        );

        ScrollPane scrollPane = new ScrollPane(mainContainer);
        scrollPane.setFitToWidth(true);
        Platform.runLater(() -> scrollPane.setVvalue(0.0));
        return new Scene(scrollPane, 1533, 800);
    }

    private static VBox createSection(String titleText, String descText) {
        Label title = createTitle(titleText);
        Label desc = new Label(descText);
        desc.setFont(Font.font("Arial", 16));
        desc.setWrapText(true);
        desc.setMaxWidth(700);
        desc.setTextFill(Color.WHITE);
        VBox box = new VBox(10, title, desc);
        box.setAlignment(Pos.CENTER);
        return box;
    }

    private static Label createTitle(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        label.setTextFill(Color.WHITE);
        return label;
    }
}
