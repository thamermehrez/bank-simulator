import java.util.ArrayList;

public abstract class Compte implements Transaction {

    protected int numero;
    protected double solde;
    protected Client client;

    protected ArrayList<String> historique = new ArrayList<>();

    public Compte(int numero, double solde, Client client) {
        this.numero = numero;
        this.solde = solde;
        this.client = client;
    }

    public int getNumero() {
        return numero;
    }

    public double getSolde() {
        return solde;
    }

    @Override
    public void deposer(double montant) {
        solde += montant;
        historique.add("Depot : " + montant);
    }

    @Override
    public void retirer(double montant) throws SoldeInsuffisantException {

        if (montant > solde) {
            throw new SoldeInsuffisantException("Solde insuffisant !");
        }

        solde -= montant;
        historique.add("Retrait : " + montant);
    }

    public void afficherHistorique() {

        System.out.println("=== HISTORIQUE ===");

        for (String h : historique) {
            System.out.println(h);
        }
    }

    public abstract void afficher();
}