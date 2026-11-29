package com.pakt.pwdb.database;

import com.pakt.pwdb.io.FilesIO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseHelper {
    private static final String URL = "jdbc:sqlite:" + FilesIO.DB_FILE_LOC;

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
