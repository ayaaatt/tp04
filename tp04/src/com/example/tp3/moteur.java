package com.example.tp3;

public class moteur {
    private String type;
    private int puissance; // chevaux

    public moteur(String type, int puissance) {
        this.type = type;
        this.puissance = puissance;
    }

    @Override
    public String toString() {
        return type + " " + puissance + "ch";
    }
}
