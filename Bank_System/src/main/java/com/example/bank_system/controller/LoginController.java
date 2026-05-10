package com.example.bank_system.controller;

import com.example.bank_system.Customer;
import com.example.bank_system.CustomerManager;
import com.example.bank_system.CurrentAccount;
import com.example.bank_system.SavingsAccount;
import com.example.bank_system.RBAMS;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.Node;

import java.io.IOException;

public class LoginController {

    @FXML private TextField nameField;
    @FXML private Label messageLabel;

    @FXML
    private void handleLogin(ActionEvent event) throws IOException {
        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            messageLabel.setText("Please enter your name.");
            return;
        }

        Customer existingCustomer = CustomerManager.findByName(name);
        if (existingCustomer == null) {
            messageLabel.setText("User not found. Please register.");
        } else {
            RBAMS.customer = existingCustomer;  // Set logged-in customer
            loadMainMenu(event);
        }
    }

    @FXML
    private void handleRegister(ActionEvent event) throws IOException {
        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            messageLabel.setText("Please enter your name.");
            return;
        }

        if (CustomerManager.findByName(name) != null) {
            messageLabel.setText("User already exists. Please login.");
            return;
        }

        Customer newCustomer = new Customer(name);
        // Add default accounts with generated account numbers
        newCustomer.addAccount(new SavingsAccount(name, "SA" + (1000 + CustomerManager.getAllCustomers().size()), 5000, 5.0));
        newCustomer.addAccount(new CurrentAccount(name, "CA" + (1000 + CustomerManager.getAllCustomers().size()), 2000, 1000));

        CustomerManager.addCustomer(newCustomer);  // Add to global list
        RBAMS.customer = newCustomer;
        loadMainMenu(event);
    }

    private void loadMainMenu(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bank_system/MainMenu.fxml"));
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("RBN - Main Menu");
    }
}
