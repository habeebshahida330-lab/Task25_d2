
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class StudentInsert {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "admin@123";

        String query = "INSERT INTO students " +
                       "(student_name, email, department, marks) " +
                       "VALUES (?, ?, ?, ?)";

        try {
            // Establish connection
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            // Prepare SQL statement
            PreparedStatement ps = con.prepareStatement(query);

            // Insert 5 student records
            for (int i = 1; i <= 5; i++) {

                System.out.println("\nEnter Student " + i + " Details");

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                System.out.print("Enter Marks: ");
                double marks = sc.nextDouble();
                sc.nextLine();

                // Set values
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, department);
                ps.setDouble(4, marks);

                // Execute insert
                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Student Inserted Successfully!");
                } else {
                    System.out.println("Student Insertion Failed!");
                }
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
