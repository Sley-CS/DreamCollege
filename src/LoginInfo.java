public class LoginInfo {

    /*__________LOGIN INFORMATIONS______________________ */
    private String username;
    private String password;

    /*__________LOGIN INFORMATIONS CONSTRUCTOR__________ */

    public LoginInfo(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /*__________LOGIN INFORMATIONS GETTER METHODS__________ */
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
