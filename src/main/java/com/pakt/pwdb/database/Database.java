package com.pakt.pwdb.database;

import com.pakt.pwdb.PasswordEntry;
import com.pakt.pwdb.io.FilesIO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.SQLException;

public class Database {

    public static void init() {
        FilesIO.createDatabaseFile();
        var sql = "CREATE TABLE IF NOT EXISTS passwords (" +
                "title TEXT NOT NULL, " +
                "password TEXT NOT NULL, " +
                "description TEXT NOT NULL)";
        try (var connection = DatabaseHelper.connect();
             var statement = connection.createStatement()) {
            statement.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void insertRow(PasswordEntry passwordEntry) {
        var sql = "INSERT INTO passwords(title, password, description) VALUES(?, ?, ?)";
        try (var connection = DatabaseHelper.connect();
             var preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, passwordEntry.getTitle());
            preparedStatement.setString(2, passwordEntry.getPassword());
            preparedStatement.setString(3, passwordEntry.getDescription());
            var affectedRows = preparedStatement.executeUpdate();
            System.out.println("Affected Rows : " + affectedRows);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateRow(PasswordEntry passwordEntry) {
        var sql = "UPDATE passwords SET password = ?, description = ? WHERE title = ?";
        try (var connection = DatabaseHelper.connect();
             var preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, passwordEntry.getPassword());
            preparedStatement.setString(2, passwordEntry.getDescription());
            preparedStatement.setString(3, passwordEntry.getTitle());
            var affectedRows = preparedStatement.executeUpdate();
            System.out.println("Affected Rows : " + affectedRows);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteRow(String title) {
        var sql = "DELETE FROM passwords WHERE title = ?";
        try (var connection = DatabaseHelper.connect();
             var preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, title);
            var affectedRows = preparedStatement.executeUpdate();
            System.out.println("Affected Rows : " + affectedRows);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public PasswordEntry getPasswordEntry(String title) {
        PasswordEntry passwordEntry = null;
        String sql = "SELECT password, description FROM passwords WHERE title = ?";
        try (var connection = DatabaseHelper.connect();
             var preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, title);

            try (var resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    passwordEntry = new PasswordEntry(
                            title, resultSet.getString("password"), resultSet.getString("description"));
                }
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return passwordEntry;
    }

    public ObservableList<String> getEntriesTitleList() {
        ObservableList<String> entriesTitleList = FXCollections.observableArrayList();
        String sql = "SELECT title FROM passwords";

        try (var connection = DatabaseHelper.connect();
             var statement = connection.createStatement();
             var resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                entriesTitleList.add(resultSet.getString("title"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return entriesTitleList;
    }
}
