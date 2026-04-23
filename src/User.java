public class User {
    protected String id;
    protected String username; // Still kept for Admin class
    protected String password;
    protected String name;

    public User(String id, String username, String password, String name) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.name = name;
    }
    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public void logout() {
        System.out.println("Logging out...");
    }

    public void updateInfo(String newUsername, String newPassword, String newName) {
        this.username = newUsername;
        this.password = newPassword;
        this.name = newName;
        System.out.println("Information updated successfully.");
    }

    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getName() { return name; }
}