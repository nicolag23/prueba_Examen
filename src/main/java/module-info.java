module com.prueba.rubilar {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.controlsfx.controls;
    requires java.sql;

    opens com.prueba.rubilar to javafx.fxml;
    opens com.prueba.rubilar.controller to javafx.fxml;
    opens com.prueba.rubilar.model to javafx.base;

    exports com.prueba.rubilar;
    exports com.prueba.rubilar.controller;
}