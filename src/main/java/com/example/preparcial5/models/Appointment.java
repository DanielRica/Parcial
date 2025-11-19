package com.example.preparcial5.models;

public class Appointment {

    private String date;
    private String time;
    private Patient patient;
    private Medic medic;
    private double price;


    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public Appointment(String date, String time, Patient patient, Medic medic, double price) {
        this.date = date;
        this.time = time;
        this.patient = patient;
        this.medic = medic;
        this.price = price;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Patient getClient() {
        return patient;
    }

    public void setClient(Patient patient) {
        this.patient = patient;
    }

    public Medic getProduct() {
        return medic;
    }

    public void setProduct(Medic medic) {
        this.medic = medic;
    }

    public double getPrice() {
    return price;}
    public void setPrice(double price) {
        this.price = price;
    }
}
