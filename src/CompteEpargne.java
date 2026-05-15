public class CompteEpargne extends Compte {

    private double taux = 0.05;

    public CompteEpargne(int numero,
                         double solde,
                         Client client) {

        super(numero, solde, client, TypeCompte.EPARGNE);
    }

    public void ajouterInteret() {
        solde += solde * taux;
    }

    @Override
    public void afficher() {

        System.out.println("COMPTE EPARGNE");
        System.out.println(numero);
        System.out.println(client.getNom());
        System.out.println(solde);
        System.out.println(carte.getNumeroCarte());
    }
}