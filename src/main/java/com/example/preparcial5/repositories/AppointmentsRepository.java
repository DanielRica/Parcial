package com.example.preparcial5.repositories;

import com.example.preparcial5.models.Appointment;
import com.example.preparcial5.models.Medic;

import java.util.ArrayList;

public class AppointmentsRepository {

    private static AppointmentsRepository instancia;
    private ArrayList<Appointment> appointments;

    private AppointmentsRepository() {
        appointments = new ArrayList<>();
    }

    public static AppointmentsRepository getInstancia() {
        if (instancia == null)
            instancia = new AppointmentsRepository();
        return instancia;
    }
    public void update(Appointment appointment) {
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getPrice()==(appointment.getPrice())) {
                appointments.set(i, appointment);
                break;
            }
        }
    }

    public void add(Appointment appointment) {
        appointments.add(appointment);
    }

    public ArrayList<Appointment> getAll() {
        return appointments;
    }
}
