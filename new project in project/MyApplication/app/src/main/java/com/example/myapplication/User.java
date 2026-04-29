package com.example.myapplication;

public class User {
    public String name;
    public String massage;

    public void getName() {
        System.out.println(name);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void getMassage() {
        System.out.println(massage);
    }

    public void setMassage(String massge) {
        this.massage = massge;
    }
}