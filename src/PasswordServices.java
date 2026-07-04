import java.time.LocalDate;
import java.util.*;
import java.sql.*;
public class PasswordServices {
    private Connection connection;

    public PasswordServices(Connection connection) {
        this.connection = connection;
    }

    public void savePassword(String website, String username, String password) {
        try {
            String q1 = "INSERT INTO PASSWORDS (WEBSITE, USERNAME, PASSWORD) VALUES (?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(q1);
            statement.setString(1, website);
            statement.setString(2, username);
            statement.setString(3, password);
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Password> getAllPasswords() {
        List<Password> passwords = new ArrayList<>();
        try {
            String q1 = "SELECT * FROM PASSWORDS";
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(q1);

            while(rs.next()) {
                Password password = new Password(rs.getInt("id"),
                rs.getString("website"),
                rs.getString("username"),
                rs.getString("password"),
                rs.getTimestamp("created_at"));

                passwords.add(password);
            }
            rs.close();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return passwords;
    }

    public void deletePassword(int id) {
        try {
            String q1 = "DELETE FROM PASSWORDS WHERE ID = ?";
            PreparedStatement statement = connection.prepareStatement(q1);
            statement.setInt(1, id);
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Password> getPasswordsCreatedToday(LocalDate today) {
        List<Password> passwords = new ArrayList<>();
        try {
            String q1 = "SELECT * FROM PASSWORDS WHERE DATE(CREATED_AT) = ?";
            PreparedStatement statement = connection.prepareStatement(q1);
            statement.setDate(1, java.sql.Date.valueOf(today));
            ResultSet rs = statement.executeQuery();

            while(rs.next()) {
                Password password = new Password(rs.getInt("id"),
                        rs.getString("website"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getTimestamp("created_at"));

                passwords.add(password);
            }
            rs.close();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return passwords;
    }

    public List<Password> searchWebsite(String website) {
        List<Password> passwords = new ArrayList<>();
        try {
            String q1 = "SELECT * FROM PASSWORDS WHERE WEBSITE LIKE ?";
            PreparedStatement statement = connection.prepareStatement(q1);
            statement.setString(1, "%"+website+"%");
            ResultSet rs = statement.executeQuery();

            while(rs.next()) {
                Password password = new Password(rs.getInt("id"),
                        rs.getString("website"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getTimestamp("created_at"));

                passwords.add(password);
            }
            rs.close();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return passwords;
    }

    public int getTotalPasswords() {
        String q1 = "SELECT COUNT(*) FROM PASSWORDS";
        int total = 0;
         try {
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(q1);
             if(rs.next()) {
                 total = rs.getInt(1);
             }
         } catch (SQLException e) {
             e.printStackTrace();
         }
         return total;
    }

    public void updatePasswordWithID(int id, String password){
        String q1 = "UPDATE PASSWORDS SET PASSWORD = ? WHERE ID = ?";
        try(PreparedStatement statement = connection.prepareStatement(q1);) {
            statement.setString(1, password);
            statement.setInt(2, id);
            int rows = statement.executeUpdate();
            if (rows == 0) {
                System.out.println("No matching record found.");
            } else {
                System.out.println("Password changed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePasswordWithWebsite(String website, String password){
        String q1 = "UPDATE PASSWORDS SET PASSWORD = ? WHERE WEBSITE = ?";
        try(PreparedStatement statement = connection.prepareStatement(q1);) {
            statement.setString(1, password);
            statement.setString(2, website);
            int rows = statement.executeUpdate();
            if (rows == 0) {
                System.out.println("No matching record found.");
            } else {
                System.out.println("Password changed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePasswordWithUsername(String username, String password){
        String q1 = "UPDATE PASSWORDS SET PASSWORD = ? WHERE USERNAME = ?";
        try(PreparedStatement statement = connection.prepareStatement(q1);) {
            statement.setString(1, password);
            statement.setString(2, username);
            int rows = statement.executeUpdate();
            if (rows == 0) {
                System.out.println("No matching record found.");
            } else {
                System.out.println("Password changed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
