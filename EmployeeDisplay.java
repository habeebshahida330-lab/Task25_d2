
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class EmployeeDisplay {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "admin@123";

        String query = "SELECT * FROM employees";

        try {

            // Establish database connection
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            // Create Statement
            Statement st = con.createStatement();

            // Execute SELECT query
            ResultSet rs = st.executeQuery(query);

            // Display employee records
            System.out.println("\n========== EMPLOYEE DETAILS ==========");

            System.out.printf("%-12s %-15s %-15s %-15s %-10s%n",
                "ID", "NAME", "DESIGNATION", "DEPARTMENT", "SALARY");

            System.out.println(
                "---------------------------------------------------------------"
            );

            boolean found = false;

            while (rs.next()) {

                found = true;

                int id = rs.getInt("employee_id");
                String name = rs.getString("employee_name");
                String designation = rs.getString("designation");
                String department = rs.getString("department");
                double salary = rs.getDouble("salary");

                System.out.printf("%-12d %-15s %-15s %-15s %.2f%n",
                    id, name, designation, department, salary);
            }

            if (!found) {
                System.out.println("No Employee Records Found!");
            }

            // Close resources
            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }
    }
}
