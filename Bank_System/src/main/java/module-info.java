
module com.example.bank_system {
        requires javafx.controls;
        requires javafx.fxml;

        opens com.example.bank_system.controller to javafx.fxml;  // <-- Add this line
        opens com.example.bank_system to javafx.fxml;             // if your FXML uses classes in this package

        exports com.example.bank_system;
        exports com.example.bank_system.controller;
        }
