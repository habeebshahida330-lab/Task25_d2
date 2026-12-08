
import java.sql.*;

public class EmployeeBatchInsertion {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "admin@123";

        String sql = "INSERT INTO employees (name, department, salary) VALUES (?, ?, ?)";

        int successCount = 0;

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            PreparedStatement ps = con.prepareStatement(sql);

            // Employee 1
            ps.setString(1, "Rahul");
            ps.setString(2, "IT");
            ps.setDouble(3, 45000);
            ps.addBatch();

            // Employee 2
            ps.setString(1, "Priya");
            ps.setString(2, "HR");
            ps.setDouble(3, 40000);
            ps.addBatch();

            // Employee 3
            ps.setString(1, "Arun");
            ps.setString(2, "Finance");
            ps.setDouble(3, 50000);
            ps.addBatch();

            // Employee 4
            ps.setString(1, "Sneha");
            ps.setString(2, "IT");
            ps.setDouble(3, 55000);
            ps.addBatch();

            // Employee 5
            ps.setString(1, "Kiran");
            ps.setString(2, "Sales");
            ps.setDouble(3, 35000);
            ps.addBatch();

            // Employee 6
            ps.setString(1, "Divya");
            ps.setString(2, "HR");
            ps.setDouble(3, 42000);
            ps.addBatch();

            // Employee 7
            ps.setString(1, "Ajay");
            ps.setString(2, "IT");
            ps.setDouble(3, 60000);
            ps.addBatch();

            // Employee 8
            ps.setString(1, "Meena");
            ps.setString(2, "Finance");
            ps.setDouble(3, 48000);
            ps.addBatch();

            // Employee 9
            ps.setString(1, "Ravi");
            ps.setString(2, "Sales");
            ps.setDouble(3, 38000);
            ps.addBatch();

            // Employee 10
            ps.setString(1, "Anu");
            ps.setString(2, "IT");
            ps.setDouble(3, 52000);
            ps.addBatch();

            // Execute all insert statements
            int[] results = ps.executeBatch();

            for (int result : results) {
                if (result == Statement.SUCCESS_NO_INFO ||
                    result > 0) {
                    successCount++;
                }
            }

            System.out.println("Batch insertion completed!");
            System.out.println("Successfully processed records: "
                               + successCount);

            ps.close();
            con.close();

        } catch (BatchUpdateException e) {

            int[] results = e.getUpdateCounts();

            for (int result : results) {
                if (result == Statement.SUCCESS_NO_INFO || result > 0) {
                    successCount++;
                }
            }

            System.out.println("Batch execution failed!");
            System.out.println("Successfully processed records: "
                               + successCount);

            System.out.println("Error: " + e.getMessage());

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
