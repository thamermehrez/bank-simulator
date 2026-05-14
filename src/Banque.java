import java.util.ArrayList;

public class Banque {

    // Liste des comptes de la banque
    private ArrayList<Compte> comptes = new ArrayList<>();

    // Générateur automatique de numéro de compte
    private static int compteurCompte = 1000;

    // Générer un numéro unique
    public int genererNumeroCompte() {
        return compteurCompte++;
    }

    // Vérifier si un compte existe déjà
    public boolean compteExiste(int numero) {

        for (Compte c : comptes) {
            if (c.getNumero() == numero) {
                return true;
            }
        }

        return false;
    }

    // Ajouter un compte dans la banque
    public void ajouterCompte(Compte c) {

        if (compteExiste(c.getNumero())) {
            System.out.println("❌ Compte deja existant !");
        } else {
            comptes.add(c);
            System.out.println("✅ Compte ajoute avec succes !");
        }
    }

    // Afficher tous les comptes
    public void afficherComptes() {

        System.out.println("\n Liste des comptes");

        for (Compte c : comptes) {
            c.afficher();
        }
    }

    // Rechercher un compte par numéro
    public Compte rechercherCompte(int numero) {

        for (Compte c : comptes) {
            if (c.getNumero() == numero) {
                return c;
            }
        }

        return null;
    }
}