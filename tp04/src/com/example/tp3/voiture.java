package com.example.tp3;

public class voiture extends motorise {
    private int nbPortes;

    public voiture(String modele, moteur moteur, double carburant, int nbPortes) {
        super(modele, moteur, carburant);
        this.nbPortes = nbPortes;
    }

    public void klaxonner() {
        System.out.println(modele + " klaxonne : « Pouet ! »");
    }

    @Override
    public String toString() {
        return super.toString() 
            + " {Voiture, portes=" + nbPortes + "}";
    }
}
