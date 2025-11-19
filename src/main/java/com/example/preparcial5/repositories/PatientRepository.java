package com.example.preparcial5.repositories;

import com.example.preparcial5.models.Patient;

import java.util.ArrayList;

public class PatientRepository {

        private static PatientRepository instancia;
        private ArrayList<Patient> patients;

        private PatientRepository() {
            patients = new ArrayList<>();
        }

        public static PatientRepository getInstancia() {
            if (instancia == null)
                instancia = new PatientRepository();
            return instancia;
        }

        public void add(Patient patient) {
            patients.add(patient);
        }

        public void update(Patient patient) {
            for (int i = 0; i < patients.size(); i++) {
                if (patients.get(i).getId().equals(patient.getId())) {
                    patients.set(i, patient);
                    break;
                }
            }
        }

        public void delete(Patient patient) {
            patients.remove(patient);
        }

        public ArrayList<Patient> getAll() {
            return patients;
        }
}
