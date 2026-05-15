import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Authentification auth = new Authentification();

        System.out.println("===== AUTHENTIFICATION =====");

        System.out.print("Login: ");
        String l = sc.nextLine();

        System.out.print("Password: ");
        String p = sc.nextLine();

        if (!auth.connecter(l, p)) {

            System.out.println("Login failed");
            return;
        }

        System.out.println("Login success");

        Banque banque = new Banque();

        int choix;

        do {

            System.out.println("\n===== MENU BANQUE =====");

            System.out.println("1. Creer compte");
            System.out.println("2. Afficher comptes");
            System.out.println("3. Depot");
            System.out.println("4. Retrait");
            System.out.println("5. Historique");
            System.out.println("6. Transfert");
            System.out.println("0. Quitter");

            System.out.print("Votre choix: ");
            choix = sc.nextInt();

            switch (choix) {

                case 1:

                    sc.nextLine();

                    System.out.print("Nom: ");
                    String nom = sc.nextLine();

                    System.out.print("Prenom: ");
                    String prenom = sc.nextLine();

                    System.out.print("ID: ");
                    int id = sc.nextInt();

                    Client client = new Client(id, nom, prenom);

                    int numero = banque.genererNumeroCompte();

                    System.out.println("Type compte:");
                    System.out.println("1. COURANT");
                    System.out.println("2. EPARGNE");

                    int type = sc.nextInt();

                    System.out.print("Solde initial: ");
                    double solde = sc.nextDouble();

                    Compte compte;

                    if (type == 1) {

                        compte = new CompteCourant(numero, solde, client);

                    } else {

                        compte = new CompteEpargne(numero, solde, client);
                    }

                    banque.ajouterCompte(compte);

                    System.out.println("Compte cree avec numero: " + numero);

                    break;

                case 2:

                    banque.afficherComptes();
                    break;

                case 3:

                    System.out.print("Numero compte: ");
                    int numDepot = sc.nextInt();

                    Compte cDepot = banque.rechercherCompte(numDepot);

                    if (cDepot != null) {

                        System.out.print("Montant: ");
                        double m1 = sc.nextDouble();

                        cDepot.deposer(m1);

                        System.out.println("Depot effectue");

                    } else {

                        System.out.println("Compte introuvable");
                    }

                    break;

                case 4:

                    System.out.print("Numero compte: ");
                    int numRetrait = sc.nextInt();

                    Compte cRetrait = banque.rechercherCompte(numRetrait);

                    if (cRetrait != null) {

                        System.out.print("Montant: ");
                        double m2 = sc.nextDouble();

                        try {

                            cRetrait.retirer(m2);

                            System.out.println("Retrait effectue");

                        } catch (Exception e) {

                            System.out.println(e.getMessage());
                        }

                    } else {

                        System.out.println("Compte introuvable");
                    }

                    break;

                case 5:

                    System.out.print("Numero compte: ");
                    int numHist = sc.nextInt();

                    Compte cHist = banque.rechercherCompte(numHist);

                    if (cHist != null) {

                        cHist.afficherHistorique();

                    } else {

                        System.out.println("Compte introuvable");
                    }

                    break;

                case 6:

                    System.out.print("Compte source: ");
                    int src = sc.nextInt();

                    System.out.print("Compte destination: ");
                    int dest = sc.nextInt();

                    System.out.print("Montant: ");
                    double montant = sc.nextDouble();

                    try {

                        banque.transfert(src, dest, montant);

                        System.out.println("Transfert effectue");

                    } catch (Exception e) {

                        System.out.println(e.getMessage());
                    }

                    break;

                case 0:

                    System.out.println("Fin programme");
                    break;

                default:

                    System.out.println("Choix invalide");
            }

        } while (choix != 0);

        sc.close();
    }
}