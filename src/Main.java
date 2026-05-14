    import java.util.Scanner;

    public class Main {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            Banque banque = new Banque();

            int choix;

            do {

                System.out.println("\n===== MENU BANQUE =====");
                System.out.println("1. Creer un compte");
                System.out.println("2. Afficher tous les comptes");
                System.out.println("3. Depot");
                System.out.println("4. Retrait");
                System.out.println("5. Historique");
                System.out.println("0. Quitter");

                System.out.print("Votre choix : ");
                choix = sc.nextInt();

                switch (choix) {

                    // 🔹 CREER COMPTE
                    case 1:

                        sc.nextLine();

                        System.out.print("Nom client : ");
                        String nom = sc.nextLine();

                        System.out.print("Prenom client : ");
                        String prenom = sc.nextLine();

                        System.out.print("ID client : ");
                        int id = sc.nextInt();

                        Client client = new Client(id, nom, prenom);

                        int numero = banque.genererNumeroCompte();

                        System.out.println("Type compte :");
                        System.out.println("1. COURANT");
                        System.out.println("2. EPARGNE");

                        int choixType = sc.nextInt();

                        TypeCompte typeCompte;

                        if (choixType == 1) {

                            typeCompte = TypeCompte.COURANT;

                        } else {

                            typeCompte = TypeCompte.EPARGNE;
                        }

                        System.out.print("Solde initial : ");
                        double solde = sc.nextDouble();

                        Compte compte;

                        if (typeCompte == TypeCompte.COURANT) {

                            compte =
                                    new CompteCourant(
                                            numero,
                                            solde,
                                            client);

                        } else {

                            compte =
                                    new CompteEpargne(
                                            numero,
                                            solde,
                                            client);
                        }

                        banque.ajouterCompte(compte);

                        System.out.println("Compte cree avec numero : " + numero);

                        break;

                    // 🔹 AFFICHER COMPTES
                    case 2:

                        banque.afficherComptes();

                        break;

                    // 🔹 DEPOT
                    case 3:

                        System.out.print("Numero compte : ");
                        int numDepot = sc.nextInt();

                        Compte cDepot = banque.rechercherCompte(numDepot);

                        if (cDepot != null) {

                            System.out.print("Montant depot : ");
                            double m1 = sc.nextDouble();

                            cDepot.deposer(m1);

                            System.out.println("Depot effectue !");
                        } else {
                            System.out.println("Compte introuvable !");
                        }

                        break;

                    // 🔹 RETRAIT
                    case 4:

                        System.out.print("Numero compte : ");
                        int numRetrait = sc.nextInt();

                        Compte cRetrait = banque.rechercherCompte(numRetrait);

                        if (cRetrait != null) {

                            System.out.print("Montant retrait : ");
                            double m2 = sc.nextDouble();

                            try {
                                cRetrait.retirer(m2);
                                System.out.println("Retrait effectue !");
                            } catch (Exception e) {
                                System.out.println(e.getMessage());
                            }

                        } else {
                            System.out.println("Compte introuvable !");
                        }

                        break;

                    // 🔹 HISTORIQUE
                    case 5:

                        System.out.print("Numero compte : ");
                        int numHist = sc.nextInt();

                        Compte cHist = banque.rechercherCompte(numHist);

                        if (cHist != null) {
                            cHist.afficherHistorique();
                        } else {
                            System.out.println("Compte introuvable !");
                        }

                        break;

                    case 0:

                        System.out.println("Fin du programme...");

                        break;

                    default:

                        System.out.println("Choix invalide !");
                }

            } while (choix != 0);

            sc.close();
        }
    }