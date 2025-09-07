
package bunny.momento;

public class User {
    protected String username;
    protected String password;

    public User(String username, String password) {  // ✅ fixed parameter name
        this.username = username;
        this.password = password;
    }

    // Getter and Setter for username
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    // Getter and Setter for password
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    // Password check method
    public boolean checkPassword(String inputPassword) {
        return password != null && password.equals(inputPassword); // ✅ safe check
    }
}