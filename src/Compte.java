import java.util.ArrayList;

public abstract class Compte implements Transaction {

    protected int numero;
    protected double solde;
    protected Client client;
    protected TypeCompte typeCompte;
    protected CarteBancaire carte;

    protected ArrayList<String> historique =
            new ArrayList<>();

    public Compte(int numero,
                  double solde,
                  Client client,
                  TypeCompte typeCompte) {

        this.numero = numero;
        this.solde = solde;
        this.client = client;
        this.typeCompte = typeCompte;

        this.carte = new CarteBancaire();
    }

    public int getNumero() {
        return numero;
    }

    public double getSolde() {
        return solde;
    }

    @Override
    public void deposer(double montant) {

        if (montant <= 0) return;

        solde += montant;

        historique.add("Depot: " + montant);
    }

    @Override
    public void retirer(double montant)
            throws SoldeInsuffisantException {

        if (montant > solde)
            throw new SoldeInsuffisantException(
                    "Solde insuffisant");

        solde -= montant;

        historique.add("Retrait: " + montant);
    }

    public void afficherHistorique() {

        for (String h : historique) {
            System.out.println(h);
        }
    }

    public abstract void afficher();
}