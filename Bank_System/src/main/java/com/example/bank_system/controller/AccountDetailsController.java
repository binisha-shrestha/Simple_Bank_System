package com.example.bank_system.controller;

import com.example.bank_system.BankAccount;
import com.example.bank_system.RBAMS;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

import java.io.IOException;

public class AccountDetailsController {

    @FXML
    private TextArea detailsArea;

    @FXML
    public void initialize() {
        StringBuilder sb = new StringBuilder();
        for (BankAccount acc : RBAMS.customer.getAccounts()) {
            sb.append("Account Holder: ").append(acc.getAccountHolderName()).append("\n")
                    .append("Account Number: ").append(acc.getAccountNumber()).append("\n")
                    .append("Balance: ").append(acc.getBalance()).append("\n")
                    .append("------------------------------\n");
        }
        detailsArea.setText(sb.toString());
    }

    @FXML
    private void goBack(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bank_system/MainMenu.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load()));
    }
}
