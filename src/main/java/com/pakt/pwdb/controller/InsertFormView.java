package com.pakt.pwdb.controller;

import com.pakt.pwdb.PasswordEntry;
import com.pakt.pwdb.database.Database;
import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class InsertFormView {

    public TextField titleField;
    public PasswordField passwordField;
    public TextField descriptionField;
    public Label formNotificationLabel;

    private final Database database = new Database();

    private AppView appView;

    public void initialize() {
        Platform.runLater(() -> titleField.requestFocus());
        titleField.textProperty().addListener(((_, _, newValue) -> {
            if (!newValue.isEmpty()) {
                formNotificationLabel.setText("");
            }
        }));
        passwordField.textProperty().addListener(((_, _, newValue) -> {
            if (!newValue.isEmpty()) {
                formNotificationLabel.setText("");
            }
        }));
        descriptionField.textProperty().addListener(((_, _, newValue) -> {
            if (!newValue.isEmpty()) {
                formNotificationLabel.setText("");
            }
        }));
    }

    public void setParentView(AppView appView) {
        this.appView = appView;
    }

    public void closeButton() {
        ((Stage)titleField.getScene().getWindow()).close();
    }

    public void insertButton() {
        if (fieldsNotEmpty()) {
            var passwordEntry = new PasswordEntry(titleField.getText(), passwordField.getText(), descriptionField.getText());
            database.insertRow(passwordEntry);
            appView.passwordsListView.getItems().clear();
            appView.updatePasswordList(database.getEntriesTitleList());
            appView.passwordsListView.getSelectionModel().select(passwordEntry.getTitle());
            clearText();
        }
    }

    private void clearText() {
        titleField.clear();
        passwordField.clear();
        descriptionField.clear();
    }

    private boolean fieldsNotEmpty() {
        return !titleField.getText().isEmpty() && !passwordField.getText().isEmpty() && !descriptionField.getText().isEmpty();
    }
}
