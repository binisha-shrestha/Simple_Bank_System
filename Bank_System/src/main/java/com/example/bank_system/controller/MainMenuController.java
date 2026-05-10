package com.example.bank_system.controller;


import com.example.bank_system.RBAMS;
import com.example.bank_system.SavingsAccount;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

import java.io.IOException;

public class MainMenuController {

    @FXML
    private void goToDeposit(ActionEvent event) throws IOException {
        loadTransactionScene(event, "deposit");
    }

    @FXML
    private void goToWithdraw(ActionEvent event) throws IOException {
        loadTransactionScene(event, "withdraw");
    }

    @FXML
    private void addInterest() {
        for (var acc : RBAMS.customer.getAccounts()) {
            if (acc instanceof SavingsAccount) {
                ((SavingsAccount) acc).addInterest();
            }
        }
    }

    @FXML
    private void viewDetails(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bank_system/AccountDetails.fxml"));
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load()));
    }

    @FXML
    private void exitApp() {
        System.exit(0);
    }

    private void loadTransactionScene(ActionEvent event, String mode) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bank_system/Transaction.fxml"));
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        Scene scene = new Scene(loader.load());
        TransactionController controller = loader.getController();
        controller.setMode(mode);
        stage.setScene(scene);
    }
    @FXML
    private void handleExit(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bank_system/Login.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Rural Bank of Nepal - Login");
    }

}
