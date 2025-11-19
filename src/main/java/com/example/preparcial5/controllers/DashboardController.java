package com.example.preparcial5.controllers;

import com.example.preparcial5.App;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class DashboardController {
    @FXML
    private StackPane mainContent;

    @FXML
    private void OnGoMedics() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/com/example/preparcial5/medics.fxml"));
            Parent medics = loader.load();

            // Obtener el controlador de Clientes
            MedicsController controller = loader.getController();

            // Reemplazar el contenido del contenedor principal
            mainContent.getChildren().clear();
            mainContent.getChildren().add(medics);
            VBox.setVgrow(medics, Priority.ALWAYS);

        } catch (IOException e) {
            mostrarAlerta("Error", "No se pudo cargar la lista de medicos", Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    @FXML
    private void OnGoPatients() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/com/example/preparcial5/patients.fxml"));
            Parent patients = loader.load();

            // Obtener el controlador de Clientes
            PatientsController controller = loader.getController();

            // Reemplazar el contenido del contenedor principal
            mainContent.getChildren().clear();
            mainContent.getChildren().add(patients);
            VBox.setVgrow(patients, Priority.ALWAYS);

        } catch (IOException e) {
            mostrarAlerta("Error", "No se pudo cargar la lista de pacientes", Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    @FXML
    private void OnGoAppointments() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/com/example/preparcial5/appointments.fxml"));
            Parent appointments = loader.load();

            // Obtener el controlador de citas
            AppointmentsController controller = loader.getController();

            // Reemplazar el contenido del contenedor principal
            mainContent.getChildren().clear();
            mainContent.getChildren().add(appointments);
            VBox.setVgrow(appointments, Priority.ALWAYS);

        } catch (IOException e) {
            mostrarAlerta("Error", "No se pudo cargar las citas", Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
