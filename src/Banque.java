import java.util.ArrayList;

public class Banque {

    private ArrayList<Compte> comptes =
            new ArrayList<>();

    private static int compteur = 1000;

    public int genererNumeroCompte() {
        return compteur++;
    }

    public void ajouterCompte(Compte c) {
        comptes.add(c);
    }

    public Compte rechercherCompte(int numero) {

        for (Compte c : comptes) {
            if (c.getNumero() == numero)
                return c;
        }

        return null;
    }

    public void afficherComptes() {

        for (Compte c : comptes) {
            c.afficher();
        }
    }

    public void transfert(int src,
                          int dest,
                          double montant)
            throws SoldeInsuffisantException {

        Compte c1 = rechercherCompte(src);
        Compte c2 = rechercherCompte(dest);

        c1.retirer(montant);
        c2.deposer(montant);
    }
}