public interface Transaction {

    void deposer(double montant);

    void retirer(double montant)
            throws SoldeInsuffisantException;
}