package com.example.tp3;

public class moto extends motorise {
    private double cylindree; // cm³

    public moto(String modele, moteur moteur, double carburant, double cylindree) {
        super(modele, moteur, carburant);
        this.cylindree = cylindree;
    }

    public void faireWheelie() {
        System.out.println(modele + " fait un wheelie !");
    }

    @Override
    public String toString() {
        return super.toString() 
            + " {Moto, cylindrée=" + cylindree + " cm³}";
    }
}
