package com.example.bank_system;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class RBAMS extends Application {

    // Static field to store the currently logged-in customer accessible by other classes
    public static Customer customer;

    @Override
    public void start(Stage stage) throws IOException {
        // Load the Login.fxml file from resources
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/bank_system/Login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());

        stage.setTitle("Rural Bank of Nepal - Login");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        // Launch the JavaFX application
        launch();
    }
}
