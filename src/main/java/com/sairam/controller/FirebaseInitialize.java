package com.sairam.controller;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Writer;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.api.core.ApiFuture;
import com.google.api.core.ApiFutureCallback;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.WriteResult;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

public class FirebaseInitialize {
   public static Firestore db;

   public static void FirebaseInitializedata(){

        try(FileInputStream serviceAccount = new FileInputStream("src\\main\\resources\\campusconnect-dd841-firebase-adminsdk-fbsvc-8ab7b0ddde.json")){
            FirebaseOptions options = new FirebaseOptions.Builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                .build();

            if(FirebaseApp.getApps().isEmpty()){
                FirebaseApp.initializeApp(options);
                System.out.println("Firebase initialized");
            }
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        db = FirestoreClient.getFirestore();

    }


    public static void addRecProfile(String collection,String document, Map<String,Object> data) throws InterruptedException, ExecutionException {
        db.collection(collection).document(document).set(data);

        System.out.println("data added");
    }

    public static void addStudProfile(String collection, String document, Map<String,Object> data) throws InterruptedException, ExecutionException {
            
        DocumentReference docref = db.collection(collection).document(document);

        ApiFuture<WriteResult> demo = docref.set(data);
        demo.get(); 

        System.out.println("data added");
    }

}