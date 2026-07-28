package com.sairam;

import com.sairam.controller.FirebaseInitialize;

import javafx.application.Application;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        FirebaseInitialize.FirebaseInitializedata();
        Application.launch(Launchpage.class);
    }
}