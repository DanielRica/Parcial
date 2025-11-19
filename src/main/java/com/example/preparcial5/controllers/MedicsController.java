package com.example.preparcial5.controllers;

import com.example.preparcial5.models.Medic;
import com.example.preparcial5.repositories.MedicRepository;
import javafx.beans.property.ReadOnlyDoubleWrapper;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class MedicsController {

    @FXML
    private TextField txtId;
    @FXML
    private TextField txtName;
    @FXML
    private ComboBox<String> cbShift;
    @FXML
    private TextField txtCategory;

    @FXML
    private TableView<Medic> tblMedics;
    @FXML
    private TableColumn<Medic, String> colId;
    @FXML
    private TableColumn<Medic, String> colName;
    @FXML
    private TableColumn<Medic, String> colShift;
    @FXML
    private TableColumn<Medic, String> colCategory;

    private MedicRepository repository;

    @FXML
    public void initialize() {
        repository = MedicRepository.getInstancia();

        colId.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getId()));
        colName.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getName()));
        colShift.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getShift()));
        colCategory.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getCategory()));

        tblMedics.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldV, newV) -> {
                    if (newV != null) {
                        txtId.setText(newV.getId());
                        txtName.setText(newV.getName());
                        txtCategory.setText(newV.getCategory());
                        cbShift.setValue(newV.getShift());

                    }
                }
        );

        cbShift.setItems(FXCollections.observableArrayList(
                "Diurno",
                "Nocturno"
        ));

        load();
    }

    private void load() {
        tblMedics.setItems(FXCollections.observableArrayList(repository.getAll()));
    }

    @FXML
    private void OnSave() {
        if (txtId.getText().isEmpty() ||
                txtName.getText().isEmpty() ||
                cbShift.getValue()== null ||
                txtCategory.getText().isEmpty()) {

            System.out.println("⚠ No puedes guardar con campos vacíos.");
            return;
        }

        try {
            Medic medic = new Medic(
                    txtId.getText().trim(),
                    txtName.getText().trim(),
                    cbShift.getValue(),
                    txtCategory.getText().trim()

            );

            repository.add(medic);
            load();
            clear();

        } catch (NumberFormatException e) {
            System.out.println("⚠ Error");
        }
    }

    @FXML
    private void OnEdit() {
        // Validar campos vacíos
        if (txtId.getText().isEmpty() ||
                txtName.getText().isEmpty() ||
                cbShift.getValue()== null ||
                txtCategory.getText().isEmpty()) {

            System.out.println("⚠ No puedes editar con campos vacíos.");
            return;
        }

        try {
            Medic medic = new Medic(
                    txtId.getText().trim(),
                    txtName.getText().trim(),
                    cbShift.getValue().trim(),
                    txtCategory.getText().trim()
            );

            repository.update(medic);
            load();
            clear();

        } catch (NumberFormatException e) {
            System.out.println("⚠ Error");
        }
    }

    @FXML
    private void OnDelete() {
        Medic medic = tblMedics.getSelectionModel().getSelectedItem();
        if (medic == null) return;

        repository.delete(medic);
        load();
        clear();
    }

    private void clear() {
        txtId.clear();
        txtName.clear();
        txtCategory.clear();
        cbShift.setValue(null);
    }
}
