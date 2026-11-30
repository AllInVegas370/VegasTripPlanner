module finalproject.vegastripplanner {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.sql;
    requires java.prefs;   // "Remember me" on the sign-in page


    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.datatype.jsr310;

    opens finalproject.vegastripplanner to com.fasterxml.jackson.databind, javafx.fxml;

    exports finalproject.vegastripplanner;
    exports finalproject.vegastripplanner.controllers;
    opens finalproject.vegastripplanner.controllers to com.fasterxml.jackson.databind, javafx.fxml;
    exports finalproject.vegastripplanner.applications;
    opens finalproject.vegastripplanner.applications to com.fasterxml.jackson.databind, javafx.fxml;
    exports finalproject.vegastripplanner.UI;
    opens finalproject.vegastripplanner.UI to com.fasterxml.jackson.databind, javafx.fxml;
    exports finalproject.vegastripplanner.database;
    opens finalproject.vegastripplanner.database to com.fasterxml.jackson.databind, javafx.fxml;
}