package com.example.tp3;

public class flotte {
    private vehicule[] parc = new vehicule[5];
    private int nb = 0;

    public void ajouter(vehicule v) {
        if (nb == parc.length) {
            vehicule[] tmp = new vehicule[parc.length * 2];
            System.arraycopy(parc, 0, tmp, 0, parc.length);
            parc = tmp;
        }
        parc[nb++] = v;
    }

    public void afficherTous() {
        System.out.println("Flotte (" + nb + " véhicules) :");
        for (int i = 0; i < nb; i++) {
            System.out.println("  • " + parc[i]);
        }
    }

    public double distanceTotale() {
        double sum = 0;
        for (int i = 0; i < nb; i++) {
            if (parc[i] instanceof motorise) {
                sum += ((motorise)parc[i]).kmTotal;
            }
        }
        return sum;
    }
}
