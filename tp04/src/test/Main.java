package test;

import java.util.Scanner;
import entities.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la capacité de la bibliothèque : ");
        int n = sc.nextInt();
        sc.nextLine();

        Bibliotheque biblio = new Bibliotheque(n);

        // Initialisation avec 2 documents
        biblio.ajouter(new Livre("Les Misérables", "Victor Hugo", 600));
        biblio.ajouter(new Dictionnaire("Larousse", "Français"));

        int choix;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Ajouter un document");
            System.out.println("2. Afficher tous les documents");
            System.out.println("3. Supprimer un document");
            System.out.println("4. Rechercher un document par numéro");
            System.out.println("5. Afficher les auteurs");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    System.out.println("1. Livre  |  2. Dictionnaire");
                    int type = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Titre : ");
                    String titre = sc.nextLine();

                    if (type == 1) {
                        System.out.print("Auteur : ");
                        String auteur = sc.nextLine();
                        System.out.print("Nombre de pages : ");
                        int pages = sc.nextInt();
                        sc.nextLine();
                        biblio.ajouter(new Livre(titre, auteur, pages));
                    } else {
                        System.out.print("Langue : ");
                        String langue = sc.nextLine();
                        biblio.ajouter(new Dictionnaire(titre, langue));
                    }
                    break;

                case 2:
                    biblio.afficherDocuments();
                    break;

                case 3:
                    System.out.print("Numéro d’enregistrement du document à supprimer : ");
                    int num = sc.nextInt();
                    Document d = biblio.document(num);
                    if (d != null && biblio.supprimer(d))
                        System.out.println("✅ Document supprimé.");
                    else
                        System.out.println("❌ Document introuvable.");
                    break;

                case 4:
                    System.out.print("Numéro d’enregistrement : ");
                    int id = sc.nextInt();
                    Document doc = biblio.document(id);
                    if (doc != null)
                        System.out.println("👉 " + doc);
                    else
                        System.out.println("❌ Aucun document trouvé.");
                    break;

                case 5:
                    biblio.afficherAuteurs();
                    break;

                case 0:
                    System.out.println("👋 Au revoir !");
                    break;

                default:
                    System.out.println("❗ Choix invalide !");
            }

        } while (choix != 0);

        sc.close();
    }
}
