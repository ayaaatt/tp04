package com.example.tp;

public class main {
    public static void main(String[] args) {
        // Création des comptes
        compte compte1 = new compte(1000.0);
        compteepargne ce = new compteepargne(500.0, 3.0);
        comptecourant cc = new comptecourant(200.0, 300.0);

        // Compte de base
        compte1.afficherDetails();
        compte1.deposer(200);
        compte1.retirer(1500); // refusé
        compte1.afficherDetails();
        System.out.println();

        // Compte épargne
        ce.afficherDetails();
        ce.appliquerInterets();
        ce.afficherDetails();
        ce.retirer(100);
        ce.afficherDetails();
        System.out.println();

        // Compte courant
        cc.afficherDetails();
        cc.retirer(400); // autorisé
        cc.afficherDetails();
        cc.retirer(200); // refusé
        cc.afficherDetails();
        System.out.println();

        // Polymorphisme
        compte poly = new compteepargne(100, 5);
        poly.afficherDetails(); // appel à la version de compteepargne
    }
}
