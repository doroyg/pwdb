package com.pakt.pwdb;

import com.pakt.pwdb.database.Database;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        Database.init();
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("app-view.fxml"));
        var scene = new Scene(fxmlLoader.load());
        stage.setTitle("com.pakt.pwdb");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
