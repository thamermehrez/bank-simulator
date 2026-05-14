public class CompteEpargne extends Compte {

    private double taux = 0.05;

    public CompteEpargne(int numero, double solde, Client client) {
        super(numero, solde, client);
    }

    public void ajouterInteret() {
        solde += solde * taux;
        historique.add("Interet ajoute");
    }

    @Override
    public void afficher() {

        System.out.println(
                "Compte Epargne | Num: "
                        + numero +
                        " | Solde: "
                        + solde +
                        " | Client: "
                        + client.getNom());
    }
}