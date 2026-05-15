public class EmployeBanque {

    private int id;
    private String nom;
    private String poste;

    public EmployeBanque(int id, String nom, String poste) {
        this.id = id;
        this.nom = nom;
        this.poste = poste;
    }

    public void afficherEmploye() {
        System.out.println("Employe: " + nom);
        System.out.println("Poste: " + poste);
    }
}