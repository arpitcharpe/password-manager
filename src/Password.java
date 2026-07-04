import java.sql.Timestamp;

public class Password {
    private int id;
    private String website;
    private String username;
    private String password;
    private Timestamp createdAt;

    public Password(int id, String website, String username, String password, Timestamp createdAt) {
        this.id = id;
        this.website = website;
        this.username = username;
        this.password = password;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }

    public String getWebsite() {
        return website;
    }
}
