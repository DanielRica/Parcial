package com.example.preparcial5.models;

public class Patient {

        private String Id;
        private String Name;
        private String LastName;
        private String Phone;

        public Patient(){

        }

        public Patient(String Id, String Name, String LastName, String Phone){
            this.Id= Id;
            this.Name= Name;
            this.LastName= LastName;
            this.Phone= Phone;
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

        public String getLastName() {
            return LastName;
        }

        public void setLastName(String lastName) {
            LastName = lastName;
        }

        public String getPhone() {
            return Phone;
        }

        public void setPhone(String phone) {
            Phone = phone;
        }

    @Override
    public String toString() {
        return Name + " " + LastName;
    }
}
