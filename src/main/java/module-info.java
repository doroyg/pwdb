module com.pakt.pwdb {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.pakt.pwdb to javafx.fxml;
    exports com.pakt.pwdb;
    exports com.pakt.pwdb.controller;
    opens com.pakt.pwdb.controller to javafx.fxml;
}