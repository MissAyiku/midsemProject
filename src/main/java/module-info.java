module com.example.school_db {
    requires javafx.controls;
    requires javafx.fxml;
    requires de.jensd.fx.glyphs.fontawesome;
    requires java.sql;
    requires org.xerial.sqlitejdbc;


    opens com.example.school_db to javafx.fxml;
    exports com.example.school_db;
    exports com.example.school_db.Controllers;
    exports com.example.school_db.Controllers.Admin;
    exports com.example.school_db.Controllers.Client;
    exports com.example.school_db.Models;
    exports com.example.school_db.Views;
}
