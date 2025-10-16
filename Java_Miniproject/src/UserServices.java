import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserServices {
    public void registerUser(String name, String password, String email) {
        try (Connection con = DBConnectionManager.getConnection()) {
            if (con == null) {
                System.out.println("Database connection failed");
                return;
            }
            PreparedStatement ps = con.prepareStatement("INSERT INTO users (username, password, email) VALUES (?, ?, ?)");
            ps.setString(1, name);
            ps.setString(2, password);
            ps.setString(3, email);
            ps.executeUpdate();
            System.out.println("User registered successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public int login(String email, String password) {
        try (Connection con = DBConnectionManager.getConnection()) {
            if (con == null) {
                System.out.println("Database connection failed");
                return -1;
            }
            PreparedStatement ps = con.prepareStatement("SELECT id FROM users WHERE email = ? AND password = ?");
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Login successful");
                return rs.getInt("id");
            } else {
                System.out.println("Invalid credentials");
                return -1;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }
}