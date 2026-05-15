import java.util.Random;

public class CarteBancaire {

    private String numeroCarte;
    private int cvv;

    public CarteBancaire() {

        Random r = new Random();

        numeroCarte =
                "4587-" + (1000 + r.nextInt(9000))
                        + "-" + (1000 + r.nextInt(9000))
                        + "-" + (1000 + r.nextInt(9000));

        cvv = 100 + r.nextInt(900);
    }

    public String getNumeroCarte() {
        return numeroCarte;
    }

    public int getCvv() {
        return cvv;
    }
}