package com.example.tp3;

public class camion extends motorise {
    private double capaciteCharge; // tonnes

    public camion(String modele, moteur moteur, double carburant, double capaciteCharge) {
        super(modele, moteur, carburant);
        this.capaciteCharge = capaciteCharge;
    }

    public void charger(double poids) {
        System.out.println(modele + " charge " 
            + poids + " t (max " + capaciteCharge + " t)");
    }

    @Override
    public String toString() {
        return super.toString() 
            + " {Camion, cap=" + capaciteCharge + " t}";
    }
}
