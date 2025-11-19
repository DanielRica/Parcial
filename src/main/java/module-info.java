module com.example.preparcial5 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires javafx.graphics;



    opens com.example.preparcial5 to javafx.fxml;
    exports com.example.preparcial5;
    exports com.example.preparcial5.controllers;
    opens com.example.preparcial5.controllers to javafx.fxml;
}