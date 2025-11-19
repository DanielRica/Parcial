package com.example.preparcial5.models;

public class Medic {
    private String Id;
    private String Name;
    private String Shift;
    private String Category;

    public Medic(){

    }

    public Medic(String Id, String Name, String Shift, String Category){
        this.Id= Id;
        this.Name= Name;
        this.Shift = Shift;
        this.Category= Category;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getShift() {
        return Shift;
    }

    public void setShift(String shift) {
        Shift = shift;
    }

    public String getCategory() {
        return Category;
    }

    public void setCategory(String category) {
        Category = category;
    }

    @Override
    public String toString() {
        return Name + ", "+Category+ ", "+Shift ;
    }

}
