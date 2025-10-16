import java.sql.Connections;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class MovieService {
    public void addMovie(String title, String genre, double price) {
        try (Connection con = DBConnectionManager.getConnection()) {
            if (con == null) {
                System.out.println("Database connection failed");
                return;
            }
            PreparedStatement ps = con.prepareStatement("INSERT INTO movies (title, genre, duration) VALUES (?, ?, ?)");
            ps.setString(1, title);
            ps.setString(2, genre);
            ps.setDouble(3, price);
            ps.executeUpdate();
            System.out.println("Movie added successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void listMovies() {
        try (Connection con = DBConnectionManager.getConnection()) {
            if (con == null) {
                System.out.println("Database connection failed");
                return;
            }
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM movies");
            System.out.println("===Movie List===");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + ", Title: " + rs.getString("title") + ", Genre: " + rs.getString("genre") + ", Price: " + rs.getDouble("price"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
