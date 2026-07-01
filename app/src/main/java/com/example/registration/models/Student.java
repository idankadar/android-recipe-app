package com.example.registration.models;

public class Student {

    private String email;
    private String phone;
    private String firstName;
    private String lastName;

    public Student(){}

    public Student(String firstName, String lastName, String email, String phone) {
        this.firstName=firstName;
        this.lastName=lastName;
        this.email = email;
        this.phone = phone;
    }

    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public void setFirstName(){
        this.firstName=firstName;
    }
    public void setLastName(){
        this.lastName=lastName;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }


}
