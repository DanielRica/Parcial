package com.example.preparcial5.repositories;

import com.example.preparcial5.models.Medic;
import com.example.preparcial5.models.Patient;

import java.util.ArrayList;

public class MedicRepository {

        private static MedicRepository instancia;
        private ArrayList<Medic> medics;

        private MedicRepository() {
            medics = new ArrayList<>();
        }

        public static MedicRepository getInstancia() {
            if (instancia == null)
                instancia = new MedicRepository();
            return instancia;
        }

        public void add(Medic medic) {
            medics.add(medic);
        }

    public void update(Medic medic) {
        for (int i = 0; i < medics.size(); i++) {
            if (medics.get(i).getId().equals(medic.getId())) {
                medics.set(i, medic);
                break;
            }
        }
    }



        public void delete(Medic medic) {
            medics.remove(medic);
        }

        public ArrayList<Medic> getAll() {
            return medics;
        }
}
