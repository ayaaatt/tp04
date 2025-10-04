package com.example.tp3;

public class main {
    public static void main(String[] args) {
        flotte flotte = new flotte();

        voiture v1 = new voiture("Clio", new moteur("Essence", 75), 50, 5);
        camion c1 = new camion("Volvo", new moteur("Diesel", 400), 200, 20);
        moto m1 = new moto("Harley", new moteur("Essence", 90), 20, 1200);
        voitureelectrique e1 = new voitureelectrique("Tesla", new moteur("Élec", 300), 85);

        flotte.ajouter(v1);
        flotte.ajouter(c1);
        flotte.ajouter(m1);
        flotte.ajouter(e1);

        flotte.afficherTous();
        System.out.println();

        v1.demarrer();
        v1.rouler(100);
        v1.refuel(20);
        v1.rouler(300);

        System.out.println();
        e1.demarrer();
        e1.rouler(200);
        e1.refuel(50);
        e1.rouler(300);

        System.out.println();
        System.out.println("Distance totale parcourue : " 
            + flotte.distanceTotale() + " km");
    }
}
