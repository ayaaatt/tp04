package entities;

public class Bibliotheque {
    private Document[] documents;
    private int nbDocuments;

    public Bibliotheque(int capacite) {
        documents = new Document[capacite];
        nbDocuments = 0;
    }

    public boolean ajouter(Document doc) {
        if (nbDocuments < documents.length) {
            documents[nbDocuments++] = doc;
            return true;
        } else {
            System.out.println("❌ Bibliothèque pleine, impossible d’ajouter !");
            return false;
        }
    }

    public boolean supprimer(Document doc) {
        for (int i = 0; i < nbDocuments; i++) {
            if (documents[i] == doc) {
                for (int j = i; j < nbDocuments - 1; j++) {
                    documents[j] = documents[j + 1];
                }
                documents[--nbDocuments] = null;
                return true;
            }
        }
        return false;
    }

    public Document document(int numEnrg) {
        for (int i = 0; i < nbDocuments; i++) {
            if (documents[i].getNumEnreg() == numEnrg)
                return documents[i];
        }
        return null;
    }

    public void afficherDocuments() {
        System.out.println("📚 Liste des documents :");
        for (int i = 0; i < nbDocuments; i++) {
            System.out.println("  - " + documents[i]);
        }
    }

    public void afficherAuteurs() {
        System.out.println("✍️ Liste des auteurs :");
        for (int i = 0; i < nbDocuments; i++) {
            if (documents[i] instanceof Livre) {
                Livre l = (Livre) documents[i];
                System.out.println("  - " + l.getAuteur());
            }
        }
    }
}
