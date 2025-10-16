import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        UserServices userService = new UserServices();
        MovieService movieService = new MovieService();
        BankingService bankingService = new BankingService();

        try(Connection con = DBConnectionManager.getConnection()) {
            if (con == null) {
                System.out.println("Database connection failed");
                return;
            }
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT COUNT(*) AS count FROM users");
            if (rs.next() && rs.getInt("count") == 0) {
                movieService.addMovie("Inception", "Sci-Fi", 10.0);
                movieService.addMovie("The Dark Knight", "Action", 12.0);
                movieService.addMovie("Interstellar", "Sci-Fi", 15.0);
            }
        } catch (Exception e) {
            e.printStackTrace();
           
        }
        System.out.println("Welcome to the Movie Ticket Booking System");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.print("Choose an option: ");
        int choice = sc.nextInt();
        sc.nextLine(); // Consume newline

        int userId = -1;
        if (choice == 1) {
            System.out.print("Enter username: ");
            String name = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();
            System.out.print("Enter email: ");
            String email = sc.nextLine();
            userService.registerUser(name, password, email);
        }
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        userId = userService.login(email, password);

        if(userId != -1) {
            movieService.listMovies();
            int movieId
                    
                
            }
        }
    }}
