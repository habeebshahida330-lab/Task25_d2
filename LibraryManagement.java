
import java.sql.*;
import java.util.Scanner;

public class LibraryManagement {

    static final String URL =
        "jdbc:mysql://localhost:3306/library_db";

    static final String USER = "root";
    static final String PASSWORD = "admin@123";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {

            Connection con = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            System.out.println("Database Connected Successfully!");

            int choice;

            do {

                System.out.println("\n===== LIBRARY MANAGEMENT =====");
                System.out.println("1. Insert New Book");
                System.out.println("2. Display All Books");
                System.out.println("3. Search Book By ID");
                System.out.println("4. Update Book Details");
                System.out.println("5. Delete Book");
                System.out.println("6. Display Available Books");
                System.out.println("7. Exit");

                System.out.print("Enter Your Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        insertBook(con);
                        break;

                    case 2:
                        displayBooks(con);
                        break;

                    case 3:
                        searchBook(con);
                        break;

                    case 4:
                        updateBook(con);
                        break;

                    case 5:
                        deleteBook(con);
                        break;

                    case 6:
                        displayAvailableBooks(con);
                        break;

                    case 7:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 7);

            con.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }

        sc.close();
    }

    // 1. Insert New Book
    static void insertBook(Connection con) throws SQLException {

        String query = "INSERT INTO books " +
            "(book_name, author, price, available_copies) " +
            "VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(query);

        sc.nextLine();

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Available Copies: ");
        int copies = sc.nextInt();

        ps.setString(1, name);
        ps.setString(2, author);
        ps.setDouble(3, price);
        ps.setInt(4, copies);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Book Inserted Successfully!");
        } else {
            System.out.println("Book Insertion Failed!");
        }

        ps.close();
    }

    // 2. Display All Books
    static void displayBooks(Connection con) throws SQLException {

        String query = "SELECT * FROM books";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(query);

        System.out.println("\n===== ALL BOOK DETAILS =====");

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println("\nBook ID: " +
                rs.getInt("book_id"));

            System.out.println("Book Name: " +
                rs.getString("book_name"));

            System.out.println("Author: " +
                rs.getString("author"));

            System.out.println("Price: " +
                rs.getDouble("price"));

            System.out.println("Available Copies: " +
                rs.getInt("available_copies"));
        }

        if (!found) {
            System.out.println("No Books Found!");
        }

        rs.close();
        st.close();
    }

    // 3. Search Book By ID
    static void searchBook(Connection con) throws SQLException {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        String query = "SELECT * FROM books WHERE book_id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("\n===== BOOK DETAILS =====");

            System.out.println("Book ID: " +
                rs.getInt("book_id"));

            System.out.println("Book Name: " +
                rs.getString("book_name"));

            System.out.println("Author: " +
                rs.getString("author"));

            System.out.println("Price: " +
                rs.getDouble("price"));

            System.out.println("Available Copies: " +
                rs.getInt("available_copies"));

        } else {

            System.out.println("Book Not Found!");
        }

        rs.close();
        ps.close();
    }

    // 4. Update Book Price and Copies
    static void updateBook(Connection con) throws SQLException {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        System.out.print("Enter New Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter New Available Copies: ");
        int copies = sc.nextInt();

        String query = "UPDATE books SET price = ?, " +
            "available_copies = ? WHERE book_id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setDouble(1, price);
        ps.setInt(2, copies);
        ps.setInt(3, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Book Updated Successfully!");
        } else {
            System.out.println("Book ID Not Found!");
        }

        ps.close();
    }

    // 5. Delete Book
    static void deleteBook(Connection con) throws SQLException {

        System.out.print("Enter Book ID to Delete: ");
        int id = sc.nextInt();

        String query = "DELETE FROM books WHERE book_id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        System.out.println("Affected Rows: " + rows);

        if (rows > 0) {
            System.out.println("Book Deleted Successfully!");
        } else {
            System.out.println("Book ID Not Found!");
        }

        ps.close();
    }

    // 6. Display Available Books
    static void displayAvailableBooks(Connection con)
            throws SQLException {

        String query =
            "SELECT * FROM books WHERE available_copies > 0";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(query);

        System.out.println("\n===== AVAILABLE BOOKS =====");

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println("\nBook ID: " +
                rs.getInt("book_id"));

            System.out.println("Book Name: " +
                rs.getString("book_name"));

            System.out.println("Author: " +
                rs.getString("author"));

            System.out.println("Price: " +
                rs.getDouble("price"));

            System.out.println("Available Copies: " +
                rs.getInt("available_copies"));
        }

        if (!found) {
            System.out.println("No Available Books!");
        }

        rs.close();
        st.close();
    }
}
