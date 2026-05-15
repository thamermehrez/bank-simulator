public class Authentification {

    private final String login = "admin";
    private final String password = "1234";

    public boolean connecter(String l, String p) {
        return login.equals(l) && password.equals(p);
    }
}