public class CompteCourant extends Compte {

    public CompteCourant(int numero,
                         double solde,
                         Client client) {

        super(numero, solde, client, TypeCompte.COURANT);
    }

    @Override
    public void afficher() {

        System.out.println("COMPTE COURANT");
        System.out.println(numero);
        System.out.println(client.getNom());
        System.out.println(solde);
        System.out.println(carte.getNumeroCarte());
    }
}