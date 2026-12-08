
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class ProductDelete {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String username = "root";
        String password = "admin@123";

        try {

            // Establish database connection
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            // Display existing products
            System.out.print("Enter Product ID to Delete: ");
            int id = sc.nextInt();

            // Check whether product exists
            String checkQuery =
                "SELECT * FROM products WHERE product_id = ?";

            PreparedStatement checkPs =
                con.prepareStatement(checkQuery);

            checkPs.setInt(1, id);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {

                System.out.println("\nProduct Found!");
                System.out.println("Product Name: " +
                    rs.getString("product_name"));

                // Delete product
                String deleteQuery =
                    "DELETE FROM products WHERE product_id = ?";

                PreparedStatement deletePs =
                    con.prepareStatement(deleteQuery);

                deletePs.setInt(1, id);

                int rows = deletePs.executeUpdate();

                System.out.println("\nAffected Rows: " + rows);

                if (rows > 0) {
                    System.out.println(
                        "Product Deleted Successfully!"
                    );
                } else {
                    System.out.println(
                        "Product Deletion Failed!"
                    );
                }

                deletePs.close();

            } else {

                System.out.println("Product ID Not Found!");

            }

            rs.close();
            checkPs.close();

            // Verify deletion by displaying all products
            System.out.println("\n===== REMAINING PRODUCTS =====");

            Statement st = con.createStatement();

            ResultSet allRs = st.executeQuery(
                "SELECT * FROM products"
            );

            boolean found = false;

            System.out.printf("%-12s %-15s %-15s %-10s %-10s%n",
                "ID", "NAME", "CATEGORY", "PRICE", "QUANTITY");

            while (allRs.next()) {

                found = true;

                System.out.printf("%-12d %-15s %-15s %-10.2f %-10d%n",
                    allRs.getInt("product_id"),
                    allRs.getString("product_name"),
                    allRs.getString("category"),
                    allRs.getDouble("price"),
                    allRs.getInt("quantity"));
            }

            if (!found) {
                System.out.println("No Products Available!");
            }

            // Close resources
            allRs.close();
            st.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }

        sc.close();
    }
}
