package com.example.tp3;

public class vehicule {
    private static int compteur = 0;
    private final int id;
    protected String modele;

    public vehicule(String modele) {
        this.id = ++compteur;
        this.modele = modele;
    }

    @Override
    public String toString() {
        return "Vehicule#" + id + " [" + modele + "]";
    }
}
