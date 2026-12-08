
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class StudentSearch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "admin@123";

        try {

            // Establish database connection
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            // Accept student ID
            System.out.print("Enter Student ID to Search: ");
            int id = sc.nextInt();

            // Prepare SQL query
            String query = "SELECT * FROM students WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            // Set student ID
            ps.setInt(1, id);

            // Execute SELECT query
            ResultSet rs = ps.executeQuery();

            // Check student record
            if (rs.next()) {

                System.out.println("\n===== STUDENT DETAILS =====");

                System.out.println("Student ID: " +
                    rs.getInt("student_id"));

                System.out.println("Student Name: " +
                    rs.getString("student_name"));

                System.out.println("Email: " +
                    rs.getString("email"));

                System.out.println("Department: " +
                    rs.getString("department"));

                System.out.println("Marks: " +
                    rs.getDouble("marks"));

            } else {

                System.out.println("Student Not Found!");

            }

            // Close resources
            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }

        sc.close();
    }
}
