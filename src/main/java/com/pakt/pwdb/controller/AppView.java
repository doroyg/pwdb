package com.pakt.pwdb.controller;

import com.pakt.pwdb.App;
import com.pakt.pwdb.PasswordEntry;
import com.pakt.pwdb.database.Database;
import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.util.Optional;

public class AppView {

    public ListView<String> passwordsListView;
    public TextField titleDisplay;
    public PasswordField passwordDisplay;
    public TextField descriptionDisplay;

    public String selectedRowTitle;

    private final Database database = new Database();

    public void initialize() {
        updatePasswordList(database.getEntriesTitleList());
        passwordsListView.getSelectionModel().selectedItemProperty().addListener((_, _, newValue) -> {
            if (newValue != null) {
                var passwordEntry = database.getPasswordEntry(newValue);
                populateDisplay(passwordEntry);
            }
        });
        passwordsListView.getSelectionModel().select(0);

        handleKeyEvents();
    }

    public void insertButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("insert-form.fxml"));
        Parent root = fxmlLoader.load();

        InsertFormView insertFormView = fxmlLoader.getController();
        insertFormView.setParentView(this);

        var insertFormStage = new Stage();
        var scene = new Scene(root);
        insertFormStage.setScene(scene);
        insertFormStage.initModality(Modality.WINDOW_MODAL);
        insertFormStage.initStyle(StageStyle.UTILITY);
        insertFormStage.initOwner(passwordsListView.getScene().getWindow());
        insertFormStage.show();
    }

    public void updateButton() throws IOException {
        selectedRowTitle = passwordsListView.getSelectionModel().getSelectedItem();
        if (selectedRowTitle != null) {
            FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("update-form.fxml"));
            Parent root = fxmlLoader.load();

            UpdateFormView updateFormView = fxmlLoader.getController();
            updateFormView.setParentView(this);

            var updateFormStage = new Stage();
            var scene = new Scene(root);
            updateFormStage.setScene(scene);
            updateFormStage.initModality(Modality.WINDOW_MODAL);
            updateFormStage.initStyle(StageStyle.UTILITY);
            updateFormStage.initOwner(passwordsListView.getScene().getWindow());
            updateFormStage.show();
        }
    }

    public void deleteButton() {
        selectedRowTitle = passwordsListView.getSelectionModel().getSelectedItem();
        if (selectedRowTitle != null) {

            var alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirm Delete");
            alert.setHeaderText("Delete this entry?");
            alert.setContentText("This action cannot be undone.");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                database.deleteRow(selectedRowTitle);
                passwordsListView.getItems().clear();
                updatePasswordList(database.getEntriesTitleList());
                passwordsListView.getSelectionModel().select(0);
            }
        }
    }

    public void closeButton() {
        Platform.exit();
    }

    public void copyPasswordButton() {
        if (!passwordDisplay.getText().isEmpty()) {
            var clipboard = Clipboard.getSystemClipboard();
            var content = new ClipboardContent();
            content.putString(passwordDisplay.getText());
            clipboard.setContent(content);
        }
    }

    public void updatePasswordList(ObservableList<String> list) {
        passwordsListView.getItems().addAll(list);
    }

    public void populateDisplay(PasswordEntry passwordEntry) {
        titleDisplay.setText(passwordEntry.getTitle());
        passwordDisplay.setText(passwordEntry.getPassword());
        descriptionDisplay.setText(passwordEntry.getDescription());
    }

    public void handleKeyEvents() {
        KeyCombination quit = new KeyCodeCombination(KeyCode.Q, KeyCombination.CONTROL_DOWN);
        KeyCombination insert = new KeyCodeCombination(KeyCode.I, KeyCombination.CONTROL_DOWN);
        KeyCombination update = new KeyCodeCombination(KeyCode.U, KeyCombination.CONTROL_DOWN);
        KeyCombination delete = new KeyCodeCombination(KeyCode.D, KeyCombination.CONTROL_DOWN);
        passwordsListView.sceneProperty().addListener((_, _, newScene) -> {
            if (newScene != null) {
                newScene.setOnKeyPressed(keyEvent -> {
                    if (quit.match(keyEvent)) {
                        Platform.exit();
                        keyEvent.consume();
                    }
                    if (insert.match(keyEvent)) {
                        try {
                            insertButton();
                        } catch (IOException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    if (update.match(keyEvent)) {
                        try {
                            updateButton();
                        } catch (IOException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    if (delete.match(keyEvent)) {
                        deleteButton();
                    }
                });
            }
        });
    }

    public void infoButton() {
        var alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Info");
        alert.setHeaderText(null);
        alert.setContentText("""
                ⦁ Shortcuts
                  - ctrl + I   INSERT
                  - ctrl + U   UPDATE
                  - ctrl + D   DELETE
                
                ⦁ Warnings
                  - All entries with identical titles will be
                    deleted when clicking the delete button.
                  - Only passwords and descriptions are
                    modifiable.""");
        alert.getDialogPane().setPrefWidth(350.00);
        alert.showAndWait();
    }
}

