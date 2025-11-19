package com.example.preparcial5.controllers;

import com.example.preparcial5.models.Patient;
import com.example.preparcial5.repositories.PatientRepository;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class PatientsController {
    @FXML
    private TextField txtId;
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtLastName;
    @FXML
    private TextField txtPhone;

    @FXML
    private TableView<Patient> tblClients;

    @FXML
    private TableColumn<Patient, String> colId;
    @FXML
    private TableColumn<Patient, String> colName;
    @FXML
    private TableColumn<Patient, String> colLastName;
    @FXML
    private TableColumn<Patient, String> colPhone;

    private PatientRepository repository;

    @FXML
    public void initialize() {
        repository = PatientRepository.getInstancia();

        colId.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getId()));
        colName.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getName()));
        colLastName.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getLastName()));
        colPhone.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getPhone()));

        tblClients.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldV, newV) -> {
                    if (newV != null) {
                        txtId.setText(newV.getId());
                        txtName.setText(newV.getName());
                        txtLastName.setText(newV.getLastName());
                        txtPhone.setText(newV.getPhone());
                    }
                }
        );

        load();
    }

    private void load() {
        tblClients.setItems(FXCollections.observableArrayList(repository.getAll()));
    }

    @FXML
    private void OnSave() {
        Patient patient = new Patient(
                txtId.getText(),
                txtName.getText(),
                txtLastName.getText(),
                txtPhone.getText()
        );

        repository.add(patient);
        load();
        clear();
    }

    @FXML
    private void OnEdit() {
        Patient patient = new Patient(
                txtId.getText(),
                txtName.getText(),
                txtLastName.getText(),
                txtPhone.getText()
        );

        repository.update(patient);
        load();
        clear();
    }

    @FXML
    private void OnDelete() {
        Patient patient = tblClients.getSelectionModel().getSelectedItem();
        if (patient == null) return;

        repository.delete(patient);
        load();
        clear();
    }

    private void clear() {
        txtId.clear();
        txtName.clear();
        txtLastName.clear();
        txtPhone.clear();
    }
}
