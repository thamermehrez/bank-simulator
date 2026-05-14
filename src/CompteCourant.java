public class CompteCourant extends Compte {

    public CompteCourant(int numero, double solde, Client client) {
        super(numero, solde, client);
    }

    @Override
    public void afficher() {

        System.out.println(
                "Compte Courant | Num: "
                        + numero +
                        " | Solde: "
                        + solde +
                        " | Client: "
                        + client.getNom());
    }
}