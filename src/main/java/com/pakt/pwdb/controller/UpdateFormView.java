package com.pakt.pwdb.controller;

import com.pakt.pwdb.PasswordEntry;
import com.pakt.pwdb.database.Database;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class UpdateFormView {

    public PasswordField passwordField;
    public TextField descriptionField;

    private final Database database = new Database();

    private AppView appView;

    public void initialize() {

    }

    public void setParentView(AppView appView) {
        this.appView = appView;
    }

    public void closeButton() {
        ((Stage)passwordField.getScene().getWindow()).close();
    }

    public void updateButton() { // BUGS
        if (fieldsNotEmpty()) {
            var passwordEntry = new PasswordEntry(appView.selectedRowTitle, passwordField.getText(), descriptionField.getText());
            database.updateRow(passwordEntry);
            appView.populateDisplay(database.getPasswordEntry(passwordEntry.getTitle()));
            closeButton();
        }
    }

    private boolean fieldsNotEmpty() {
        return !passwordField.getText().isEmpty() && !descriptionField.getText().isEmpty();
    }
}
