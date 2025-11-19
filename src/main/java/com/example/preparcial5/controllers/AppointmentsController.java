package com.example.preparcial5.controllers;

import com.example.preparcial5.models.Patient;
import com.example.preparcial5.models.Medic;
import com.example.preparcial5.models.Appointment;
import com.example.preparcial5.repositories.PatientRepository;
import com.example.preparcial5.repositories.MedicRepository;
import com.example.preparcial5.repositories.AppointmentsRepository;

import javafx.beans.property.ReadOnlyDoubleWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;


import java.time.LocalDate;

public class AppointmentsController {

    @FXML
    private ComboBox<Patient> cbPatient;
    @FXML
    private ComboBox<String> cbTime;

    @FXML
    private ComboBox<Medic> cbMedic;

    @FXML
    private TextField txtPrice;

    @FXML
    private TableView<Appointment> tblAppointments;

    @FXML
    private TableColumn<Appointment, String> colPatient;

    @FXML
    private TableColumn<Appointment, String> colMedic;

    @FXML
    private TableColumn<Appointment, String> colDate;
    @FXML
    private TableColumn<Appointment, String> colTime;

    @FXML
    private TableColumn<Appointment, Number> colPrice;

    private PatientRepository patientRepository;
    private MedicRepository medicRepository;
    private AppointmentsRepository appointmentsRepository;

    @FXML
    public void initialize() {
        patientRepository = PatientRepository.getInstancia();
        medicRepository = MedicRepository.getInstancia();
        appointmentsRepository = AppointmentsRepository.getInstancia();

        // Cargar datos en ComboBox
        cbPatient.setItems(FXCollections.observableArrayList(patientRepository.getAll()));
        cbMedic.setItems(FXCollections.observableArrayList(medicRepository.getAll()));


        // Configurar columnas
        colPatient.setCellValueFactory(v -> new ReadOnlyStringWrapper(v.getValue().getClient().toString()));
        colMedic.setCellValueFactory(v -> new ReadOnlyStringWrapper(v.getValue().getProduct().toString()));
        colDate.setCellValueFactory(v -> new ReadOnlyStringWrapper(v.getValue().getDate()));
        colTime.setCellValueFactory(v -> new ReadOnlyStringWrapper(v.getValue().getTime()));
        colPrice.setCellValueFactory(v -> new ReadOnlyDoubleWrapper(v.getValue().getPrice()));

        loadTable();

        cbTime.setItems(FXCollections.observableArrayList(
                "08:00 AM",
                "09:00 AM",
                "10:00 AM",
                "11:00 AM",
                "01:00 PM",
                "02:00 PM",
                "03:00 PM",
                "04:00 PM",
                "05:00 PM",
                "06:00 PM",
                "07:00 PM",
                "08:00 PM"
        ));
    }

    @FXML
    private void OnMedicSelected(ActionEvent event) {
        update();
    }


//     -------------------------
//      ACTUALIZAR PRECIO
//     -------------------------
    private void update() {
        Appointment appointment = tblAppointments.getSelectionModel().getSelectedItem();
        if (appointment != null) {
            txtPrice.setText("$" + appointment.getPrice());

        }
    }



    // -------------------------
    //  REGISTRAR CITA
    // -------------------------
    @FXML
    private void OnRegisterAppointment(ActionEvent event) {
        Patient patient = cbPatient.getValue();
        Medic medic = cbMedic.getValue();

        if (patient == null || medic == null) {
            showAlert("Debe seleccionar un paciente y un medico.");
            return;
        }

        if (cbTime.getValue() == null) {
            showAlert("Debe seleccionar una hora para la cita.");
            return;
        }

        double price;
        try {
            price = Double.parseDouble(txtPrice.getText());
            if (price <= 0) {
                showAlert("El precio debe ser mayor a 0.");
                return;
            }
        } catch (NumberFormatException e) {
            showAlert("El precio debe ser un número.");
            return;
        }



        // Fecha actual REAL
        String date = LocalDate.now().toString();

        Appointment appointment = new Appointment(date,cbTime.getValue(), patient, medic, price);
        appointmentsRepository.add(appointment);

        loadTable();
        clearForm();
    }

    // -------------------------
    //  CARGAR TABLA
    // -------------------------
    private void loadTable() {
        tblAppointments.setItems(FXCollections.observableArrayList(appointmentsRepository.getAll()));
    }

    // -------------------------
    //  LIMPIAR CAMPOS
    // -------------------------
    private void clearForm() {
        cbPatient.setValue(null);
        cbMedic.setValue(null);
        txtPrice.setText("$0");
        cbTime.setValue(null);
    }

    // -------------------------
    //  ALERTA
    // -------------------------
    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
