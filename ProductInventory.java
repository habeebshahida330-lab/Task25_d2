
import java.sql.*;
import java.util.Scanner;

public class ProductInventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Database connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/store_db",
                "root",
                "admin@123"
            );

            // 1. Products with quantity below 10
            String q1 = "SELECT * FROM products WHERE quantity < ?";
            PreparedStatement ps1 = con.prepareStatement(q1);
            ps1.setInt(1, 10);

            ResultSet rs1 = ps1.executeQuery();

            System.out.println("\nProducts with Low Stock:");

            while (rs1.next()) {
                System.out.println(
                    rs1.getString("product_name") + " " +
                    rs1.getInt("quantity")
                );
            }

            // 2. Total inventory value
            String q2 = "SELECT SUM(price * quantity) AS total FROM products";
            PreparedStatement ps2 = con.prepareStatement(q2);

            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                System.out.println("\nTotal Inventory Value: "
                    + rs2.getDouble("total"));
            }

            // 3. Products belonging to a particular category
            System.out.print("\nEnter category: ");
            String category = sc.nextLine();

            String q3 = "SELECT * FROM products WHERE category = ?";
            PreparedStatement ps3 = con.prepareStatement(q3);
            ps3.setString(1, category);

            ResultSet rs3 = ps3.executeQuery();

            System.out.println("\nProducts in " + category + ":");

            while (rs3.next()) {
                System.out.println(
                    rs3.getString("product_name") + " " +
                    rs3.getDouble("price")
                );
            }

            // 4. Most expensive product
            String q4 = "SELECT * FROM products ORDER BY price DESC LIMIT 1";
            PreparedStatement ps4 = con.prepareStatement(q4);

            ResultSet rs4 = ps4.executeQuery();

            if (rs4.next()) {
                System.out.println("\nMost Expensive Product:");
                System.out.println(
                    rs4.getString("product_name") + " " +
                    rs4.getDouble("price")
                );
            }

            // 5. Products sorted by price
            String q5 = "SELECT * FROM products ORDER BY price ASC";
            PreparedStatement ps5 = con.prepareStatement(q5);

            ResultSet rs5 = ps5.executeQuery();

            System.out.println("\nProducts Sorted by Price:");

            while (rs5.next()) {
                System.out.println(
                    rs5.getString("product_name") + " " +
                    rs5.getDouble("price")
                );
            }

            // 6. Update stock quantity
            System.out.print("\nEnter product ID: ");
            int id = sc.nextInt();

            System.out.print("Enter new stock quantity: ");
            int stock = sc.nextInt();

            String q6 = "UPDATE products SET quantity = quantity + ? WHERE id = ?";
            PreparedStatement ps6 = con.prepareStatement(q6);

            ps6.setInt(1, stock);
            ps6.setInt(2, id);

            int rows = ps6.executeUpdate();

            if (rows > 0) {
                System.out.println("Stock updated successfully!");
            } else {
                System.out.println("Product ID not found!");
            }

            // Close resources
            rs1.close();
            rs2.close();
            rs3.close();
            rs4.close();
            rs5.close();

            ps1.close();
            ps2.close();
            ps3.close();
            ps4.close();
            ps5.close();
            ps6.close();

            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
