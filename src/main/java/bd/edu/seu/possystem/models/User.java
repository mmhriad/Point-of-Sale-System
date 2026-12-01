package bd.edu.seu.possystem.models;

public class User {
    private String username;
    private String password;
    private String reEnterPassword;
    private String role;

    public User() {
    }
    public User(String username, String password, String reEnterPassword, String role){
        this.username= username;
        this.password = password;
        this.reEnterPassword = reEnterPassword;
        this.role = role;
    }

    public User(String username, String password) {
        this.username= username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getReEnterPassword() {
        return reEnterPassword;
    }

    public void setReEnterPassword(String reEnterPassword) {
        this.reEnterPassword = reEnterPassword;
    }
}
