
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class EmployeeSalaryUpdate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "admin@123";

        try {

            // Establish database connection
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            // Accept employee details
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            // Prepare UPDATE query
            String query = "UPDATE employees SET salary = ? WHERE employee_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            // Set values
            ps.setDouble(1, salary);
            ps.setInt(2, id);

            // Execute update
            int rows = ps.executeUpdate();

            // Check affected rows
            if (rows > 0) {
                System.out.println("Employee Salary Updated Successfully!");
            } else {
                System.out.println("Employee ID Not Found! Update Failed.");
            }

            // Close resources
            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }

        sc.close();
    }
}
