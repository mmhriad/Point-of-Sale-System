module bd.edu.seu.possystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.graphics;
    requires javafx.base;


    opens bd.edu.seu.possystem to javafx.fxml;
    exports bd.edu.seu.possystem;
    opens bd.edu.seu.possystem.controllers to javafx.fxml;
    exports bd.edu.seu.possystem.controllers;
    opens bd.edu.seu.possystem.models to javafx.base;
    exports bd.edu.seu.possystem.models;
    exports bd.edu.seu.possystem.services;
    exports bd.edu.seu.possystem.interfaces;
}