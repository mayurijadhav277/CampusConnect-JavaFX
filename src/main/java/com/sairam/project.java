
package com.sairam;



import javafx.application.Application;
import javafx.geometry.Pos;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

 public class project {

    public static Scene getProjectScene(Stage primaryStage) {
  
        Text tx = new Text("PROJECTS");
        Image image = new Image("/Assets/SMTS.jpeg");
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(300);
        imageView.setPreserveRatio(true);  

        Label title = new Label("Smart Energy Metering System");
        title.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        Text description10 = new Text("This student is currently working on the development of a smart energy metering system utilizing Arduino and IoT-based sensors to monitor real-time electricity consumption.");
        description10.setWrappingWidth(280);
        description10.setStyle("-fx-font-size: 14px;");

        Image profileImg = new Image("/Assets/s1.jpg");
        ImageView profileView = new ImageView(profileImg);
        profileView.setFitWidth(40);
        profileView.setFitHeight(40);
        profileView.setPreserveRatio(true);
        profileView.setSmooth(true);

        Circle clip = new Circle(15, 15, 15); // x, y, radius
        profileView.setClip(clip);

        Label profileName = new Label("Sairam Pardeshi");
        profileName.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");

        HBox profileBox = new HBox(10, profileView, profileName);
        profileBox.setAlignment(Pos.CENTER_LEFT);


        VBox vb = new VBox(10,profileBox, imageView, title, description10);
        vb.setAlignment(Pos.TOP_CENTER);

    
        vb.setStyle(
            "-fx-background-color: white; " +
            "-fx-padding: 15; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.3, 0, 4);"
        );
        applyHoverZoomEffect(vb);

        
        Image image1 = new Image("/Assets/ET.jpeg");
        ImageView imageView1 = new ImageView(image1);
        imageView1.setFitWidth(300);
        imageView1.setPreserveRatio(true);        

        Label title1= new Label("Electronic testing");
        title1.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        Text description1 = new Text("John and Bob are collaborating on a science fair project to design a low-cost magnifying inspection system for electronics testing.");

        description1.setWrappingWidth(280);
        description1.setStyle("-fx-font-size: 14px;");

        Image profileImg2 = new Image("/Assets/s2.jpg");
        ImageView profileView2 = new ImageView(profileImg2);
        profileView2.setFitWidth(30);
        profileView2.setFitHeight(30);
        profileView2.setPreserveRatio(true);
        profileView2.setSmooth(true);

        Circle clip2 = new Circle(15, 15, 15); // x, y, radius
        profileView2.setClip(clip2);

        Label profileName2 = new Label("Sudarshan Patil");
        profileName2.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");

        HBox profileBox2 = new HBox(10, profileView2, profileName2);
        profileBox2.setAlignment(Pos.CENTER_LEFT);


        VBox vb1 = new VBox(10, profileBox2,imageView1, title1, description1);
        vb1.setAlignment(Pos.TOP_CENTER);
        vb1.setStyle(
            "-fx-background-color: white; " +
            "-fx-padding: 15; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.3, 0, 4);"
        );
        applyHoverZoomEffect(vb1);

        Image image2 = new Image("/Assets/OAS.jpg");
        ImageView imageView8 = new ImageView(image2);
        imageView8.setFitWidth(300);
        imageView8.setPreserveRatio(true);        

        Label title2= new Label("Obstacle Avoiding Robotic Car");
        title2.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        Text description2 = new Text("Rohan is building an obstacle-avoiding robotic car using ultrasonic sensors and microcontrollers for his school’s robotics showcase.");

        description2.setWrappingWidth(280);
        description2.setStyle("-fx-font-size: 14px;");

        Image profileImg3 = new Image("/Assets/s13.jpg");
        ImageView profileView3 = new ImageView(profileImg3);
        profileView3.setFitWidth(30);
        profileView3.setFitHeight(30);
        profileView3.setPreserveRatio(true);
        profileView3.setSmooth(true);

        Circle clip3 = new Circle(15, 15, 15); 
        profileView3.setClip(clip3);

        Label profileName3 = new Label("Deepak Lende");
        profileName3.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");

        HBox profileBox3= new HBox(10, profileView3, profileName3);
        profileBox3.setAlignment(Pos.CENTER_LEFT);


        VBox vb3 = new VBox(10,profileBox3, imageView8, title2, description2);
        vb3.setAlignment(Pos.TOP_CENTER);
        vb3.setStyle(
            "-fx-background-color: white; " +
            "-fx-padding: 15; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.3, 0, 4);"
        
        );
        applyHoverZoomEffect(vb3);

            
        Image image4 = new Image("/Assets/hackthones.jpeg");
        ImageView imageView4 = new ImageView(image4);
        imageView4.setFitWidth(300);
        imageView4.setPreserveRatio(true);  

        Label title4 = new Label(" Students are Participating in hackthons");
        title4.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        Text description4 = new Text("Students are collaboratively presenting their interdisciplinary tech project, demonstrating elements of AI, robotics, or digital design as part of showcase.");
        description4.setWrappingWidth(280);
        description4.setStyle("-fx-font-size: 14px;");
        Image profileImg4 = new Image("/Assets/s4.jpg");
        ImageView profileView4 = new ImageView(profileImg4);
        profileView4.setFitWidth(30);
        profileView4.setFitHeight(30);
        profileView4.setPreserveRatio(true);
        profileView4.setSmooth(true);

        Circle clip4 = new Circle(15, 15, 15); // x, y, radius
        profileView4.setClip(clip4);

        Label profileName4 = new Label("Aryan Nale");
        profileName4.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");

        HBox profileBox4 = new HBox(10,profileView4, profileName4);
        profileBox4.setAlignment(Pos.CENTER_LEFT);


        VBox vb4 = new VBox(10, profileBox4,imageView4, title4, description4);
        vb4.setAlignment(Pos.TOP_CENTER);
        vb4.setStyle(
            "-fx-background-color: white; " +
            "-fx-padding: 15; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.3, 0, 4);"
        );
        applyHoverZoomEffect(vb4);


        
        Image image5 = new Image("/Assets/Drone.png");
        ImageView imageView5 = new ImageView(image5);
        imageView5.setFitWidth(300);
        imageView5.setPreserveRatio(true);  

        Label title5 = new Label("Drone System");
        title5.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        Text description5= new Text("These students are implementing an Drone Based  system. Their project involves real-time monitoring and alert systems using Raspberry Pi and cloud integration.");
        description5.setWrappingWidth(280);
        description5.setStyle("-fx-font-size: 14px;");

        Image profileImg5 = new Image("/Assets/s5.jpg");
        ImageView profileView5 = new ImageView(profileImg5);
        profileView5.setFitWidth(40);
        profileView5.setFitHeight(40);
        profileView5.setPreserveRatio(true);
        profileView5.setSmooth(true);

        Circle clip5 = new Circle(15, 15, 15); // x, y, radius
        profileView5.setClip(clip5);

        Label profileName5 = new Label("Emily Parker");
        profileName5.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");

        HBox profileBox5 = new HBox(10, profileView5, profileName5);
        profileBox5.setAlignment(Pos.CENTER_LEFT);


        VBox vb5 = new VBox(10, profileBox5, imageView5, title5, description5);
        vb5.setAlignment(Pos.TOP_CENTER);
        vb5.setStyle(
            "-fx-background-color: white; " +
            "-fx-padding: 15; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.3, 0, 4);"
        );
        applyHoverZoomEffect(vb5);
        
        
        HBox hb1 = new HBox(10,vb,vb1,vb3,vb4,vb5);
        hb1.setAlignment(Pos.TOP_CENTER);
        hb1.setStyle("-fx-background-color: #3584eaff;");



        ScrollPane scrollPane1 = new ScrollPane(hb1);
        scrollPane1.setPannable(true);
        scrollPane1.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane1.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane1.setFitToHeight(true);

    
        
        Image image6= new Image("/Assets/datavis.jpg");
        ImageView imageView6 = new ImageView(image6);
        imageView6.setFitWidth(300);
        imageView6.setPreserveRatio(true);  

        Label title6= new Label("Project On Data Visualization");
        title6.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        Text description6 = new Text("She is currently  working on  Data Visualization.");
        description6.setWrappingWidth(280);
        description6.setStyle("-fx-font-size: 14px;");

        Image profileImg6 = new Image("/Assets/s6.jpg");
        ImageView profileView6 = new ImageView(profileImg6);
        profileView6.setFitWidth(40);
        profileView6.setFitHeight(40);
        profileView6.setPreserveRatio(true);
        profileView6.setSmooth(true);

        Circle clip6 = new Circle(15, 15, 15); // x, y, radius
        profileView6.setClip(clip6);

        Label profileName6 = new Label("Shravani Yeola");
        profileName6.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");

        HBox profileBox6 = new HBox(10, profileView6, profileName6);
        profileBox6.setAlignment(Pos.CENTER_LEFT);


        VBox vb6 = new VBox(10, profileBox6,imageView6, title6, description6);
        vb6.setAlignment(Pos.TOP_CENTER);
        vb6.setStyle(
            "-fx-background-color: white; " +
            "-fx-padding: 15; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.3, 0, 4);"
        );
        applyHoverZoomEffect(vb6);

        
        Image image7 = new Image("/Assets/facerec.jpg");
        ImageView imageView7 = new ImageView(image7);
        imageView7.setFitWidth(300);
        imageView7.setPreserveRatio(true);        

        Label title7= new Label("Smart Attendance System using Face Recognition");
        title7.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        Text description7 = new Text("A team of students is designing a facial recognition system for automatic student attendance during lectures, reducing manual errors and ensuring contactless interaction.");
        description7.setWrappingWidth(280);
        description7.setStyle("-fx-font-size: 14px;");

        Image profileImg7 = new Image("/Assets/s7.jpg");
        ImageView profileView7 = new ImageView(profileImg7);
        profileView7.setFitWidth(40);
        profileView7.setFitHeight(40);
        profileView7.setPreserveRatio(true);
        profileView7.setSmooth(true);

        Circle clip7 = new Circle(15, 15, 15); // x, y, radius
        profileView7.setClip(clip7);

        Label profileName7 = new Label("Nancy Tyagi");
        profileName7.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");

        HBox profileBox7 = new HBox(10, profileView7, profileName7);
        profileBox7.setAlignment(Pos.CENTER_LEFT);


        VBox vb7 = new VBox(10, profileBox7,imageView7, title7, description7);
        vb7.setAlignment(Pos.CENTER_LEFT);
        vb7.setStyle(
            "-fx-background-color: white; " +
            "-fx-padding: 15; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.3, 0, 4);"
        );
        applyHoverZoomEffect(vb7);



        Image image8 = new Image("/Assets/health-care.jpg");
        ImageView imageView11= new ImageView(image8);
        imageView11.setFitWidth(300);
        imageView11.setPreserveRatio(true);        

        Label title8= new Label("Health Buddy – A Virtual Wellness Assistant");
        title8.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        Text description8 = new Text("These students are creating a chatbot-powered mobile app to help users monitor their mental and physical health, integrating features like mood tracking, guided meditation, and symptom checkers");
        description8.setWrappingWidth(280);
        description8.setStyle("-fx-font-size: 14px;");

        Image profileImg8 = new Image("/Assets/s8.jpg");
        ImageView profileView8 = new ImageView(profileImg8);
        profileView8.setFitWidth(40);
        profileView8.setFitHeight(40);
        profileView8.setPreserveRatio(true);
        profileView8.setSmooth(true);

        Circle clip8 = new Circle(15, 15, 15); 
        profileView8.setClip(clip8);

        Label profileName8 = new Label("Yashasvi Mahadule");
        profileName8.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");

        HBox profileBox8 = new HBox(10, profileView8, profileName8);
        profileBox8.setAlignment(Pos.CENTER_LEFT);


        VBox vb8 = new VBox(10, profileBox8,imageView11, title8, description8);
        vb8.setAlignment(Pos.TOP_CENTER);
        vb8.setStyle(
            "-fx-background-color: white; " +
            "-fx-padding: 15; " +
            
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.3, 0, 4);"
        );
        applyHoverZoomEffect(vb8);

            
        Image image9 = new Image("/Assets/studH.jpg");
        ImageView imageView10 = new ImageView(image9);
        imageView10.setFitWidth(300);
        imageView10.setPreserveRatio(true);  

        Label title9 = new Label(" Students are Participating in hackthons");
        title9.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        Text description9 = new Text("Students are collaboratively presenting their interdisciplinary tech project, demonstrating elements of AI, robotics, or digital design as part of showcase.");
        description9.setWrappingWidth(280);
        description9.setStyle("-fx-font-size: 14px;");

        Image profileImg9 = new Image("/Assets/s9.jpg");
        ImageView profileView9 = new ImageView(profileImg9);
        profileView9.setFitWidth(40);
        profileView9.setFitHeight(40);
        profileView9.setPreserveRatio(true);
        profileView9.setSmooth(true);

        Circle clip9 = new Circle(15, 15, 15); // x, y, radius
        profileView9.setClip(clip9);

        Label profileName9 = new Label("Jiya Patesh");
        profileName9.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");

        HBox profileBox9 = new HBox(10, profileView9, profileName9);
        profileBox9.setAlignment(Pos.CENTER_LEFT);


        VBox vb9 = new VBox(10, profileBox9,imageView10, title9, description9);
        vb9.setAlignment(Pos.TOP_CENTER);
        vb9.setStyle(
            "-fx-background-color: white; " +
            "-fx-padding: 15; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.3, 0, 4);"
        );
        applyHoverZoomEffect(vb9);

        Image image10 = new Image("/Assets/happ.jpg");
        ImageView imageView12 = new ImageView(image10);
        imageView12.setFitWidth(300);
        imageView12.setPreserveRatio(true);  

        Label title10 = new Label("Health App");
        title10.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        Text description12 = new Text("He is devloping a mobile Application for Health");
        description12.setWrappingWidth(280);
        description12.setStyle("-fx-font-size: 14px;");

        Image profileImg10 = new Image("/Assets/s10.jpg");
        ImageView profileView10 = new ImageView(profileImg10);
        profileView10.setFitWidth(40);
        profileView10.setFitHeight(40);
        profileView10.setPreserveRatio(true);
        profileView10.setSmooth(true);

        Circle clip10 = new Circle(15, 15, 15); // x, y, radius
        profileView10.setClip(clip10);

        Label profileName10 = new Label("Harshada Giri");
        profileName10.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");

        HBox profileBox10 = new HBox(10, profileView10, profileName10);
        profileBox10.setAlignment(Pos.CENTER_LEFT);


        VBox vb10 = new VBox(10, profileBox10,imageView12, title10, description12);
        vb10.setAlignment(Pos.TOP_CENTER);
        vb10.setStyle(
            "-fx-background-color: white; " +
            "-fx-padding: 15; " +

            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.3, 0, 4);"
        );
        applyHoverZoomEffect(vb10);      
        
        HBox hb2 = new HBox(10,vb6,vb7,vb8,vb9,vb10);
        hb2.setAlignment(Pos.BOTTOM_CENTER);
        hb2.setStyle("-fx-background-color: #3584eaff ;");

        ScrollPane Scrollpane2 = new ScrollPane(hb2);
        Scrollpane2.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        Scrollpane2.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        Scrollpane2.setPannable(true);
        Scrollpane2.setFitToHeight(true);
      
        Label iotLabel = new Label("IOT Projects");
        Button homeButton = new Button(" Home");
        homeButton.setStyle("-fx-background-color: #2196f3; -fx-text-fill: white; -fx-font-weight: bold;");
        homeButton.setOnAction(e -> {
        Scene homeScene = Homepage.getHomeScene(primaryStage,Homepage.userDetails);
        primaryStage.setScene(homeScene);
        });

        iotLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        HBox iotLabelBox = new HBox(60, iotLabel, homeButton);
        iotLabelBox.setAlignment(Pos.CENTER);  // This centers the label inside the HBox

        Label webDevLabel = new Label("Web Development Projects");
        webDevLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        HBox webLabelBox = new HBox(webDevLabel);
        webLabelBox.setAlignment(Pos.CENTER);
        
        
        VBox root = new VBox(5,
            iotLabelBox,
            scrollPane1,
            webLabelBox,
            Scrollpane2
        );



        Scene sc = new Scene( root,1533, 800);
       // arg0.setFullScreen(true);
        primaryStage.setScene(sc);
        primaryStage.setTitle("PROJECTS");

        root.setStyle("-fx-background-color: #3584eaff");

        primaryStage.show();
        return sc;
        

        }  
        public static void applyHoverZoomEffect(javafx.scene.Node node) {
        node.setOnMouseEntered(e -> {
            node.setScaleX(1.05);
            node.setScaleY(1.05);
        });
        node.setOnMouseExited(e -> {
            node.setScaleX(1.0);
            node.setScaleY(1.0);
        });
    }
}