package com.example.bank_system.controller;


import com.example.bank_system.BankAccount;
import com.example.bank_system.InsufficientBalanceException;
import com.example.bank_system.RBAMS;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

import java.io.IOException;

public class TransactionController {

    @FXML
    private ChoiceBox<String> accountChoice;

    @FXML
    private TextField amountField;

    @FXML
    private Label statusLabel;

    private String mode; // "deposit" or "withdraw"

    public void setMode(String mode) {
        this.mode = mode;
    }

    @FXML
    public void initialize() {
        accountChoice.getItems().addAll("Savings", "Current");
        accountChoice.setValue("Savings");
    }

    @FXML
    private void handleTransaction(ActionEvent event) {
        BankAccount account = accountChoice.getValue().equals("Savings")
                ? RBAMS.customer.getAccounts().get(0)
                : RBAMS.customer.getAccounts().get(1);

        try {
            double amount = Double.parseDouble(amountField.getText());
            if (amount <= 0) {
                statusLabel.setText("Amount must be positive.");
                return;
            }

            if ("deposit".equals(mode)) {
                account.deposit(amount);
                statusLabel.setStyle("-fx-text-fill: green;");
                statusLabel.setText("Deposit successful.");
            } else {
                account.withdraw(amount);
                statusLabel.setStyle("-fx-text-fill: green;");
                statusLabel.setText("Withdrawal successful.");
            }
        } catch (NumberFormatException e) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Invalid amount entered.");
        } catch (InsufficientBalanceException e) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void goBack(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bank_system/MainMenu.fxml"));
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load()));
    }
}
