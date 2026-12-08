
import java.sql.*;
import java.util.Scanner;

public class BankTransaction {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/bank_db";
        String username = "root";
        String password = "admin@123";

        Connection con = null;

        try {
            // Accept account details
            System.out.print("Enter sender account number: ");
            int sender = sc.nextInt();

            System.out.print("Enter receiver account number: ");
            int receiver = sc.nextInt();

            System.out.print("Enter transfer amount: ");
            double amount = sc.nextDouble();

            if (amount <= 0) {
                System.out.println("Invalid transfer amount!");
                return;
            }

            // Connect to database
            con = DriverManager.getConnection(url, username, password);

            // Disable auto commit
            con.setAutoCommit(false);

            // Check whether both accounts exist
            String checkSql =
                "SELECT balance FROM accounts WHERE account_number = ?";

            PreparedStatement checkPs = con.prepareStatement(checkSql);

            checkPs.setInt(1, sender);
            ResultSet senderRs = checkPs.executeQuery();

            if (!senderRs.next()) {
                throw new SQLException("Sender account not found!");
            }

            double senderBalance = senderRs.getDouble("balance");

            checkPs.setInt(1, receiver);
            ResultSet receiverRs = checkPs.executeQuery();

            if (!receiverRs.next()) {
                throw new SQLException("Receiver account not found!");
            }

            if (sender == receiver) {
                throw new SQLException("Sender and receiver cannot be the same!");
            }

            // Check available balance
            if (senderBalance < amount) {
                throw new SQLException("Insufficient balance!");
            }

            // Deduct money from sender
            String debitSql =
                "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";

            PreparedStatement debitPs = con.prepareStatement(debitSql);

            debitPs.setDouble(1, amount);
            debitPs.setInt(2, sender);

            int debitResult = debitPs.executeUpdate();

            if (debitResult != 1) {
                throw new SQLException("Money deduction failed!");
            }

            // Add money to receiver
            String creditSql =
                "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

            PreparedStatement creditPs = con.prepareStatement(creditSql);

            creditPs.setDouble(1, amount);
            creditPs.setInt(2, receiver);

            int creditResult = creditPs.executeUpdate();

            if (creditResult != 1) {
                throw new SQLException("Money addition failed!");
            }

            // Save both operations
            con.commit();

            System.out.println("Money transferred successfully!");

            debitPs.close();
            creditPs.close();
            checkPs.close();

        } catch (Exception e) {

            try {
                if (con != null) {
                    // Cancel all changes
                    con.rollback();
                    System.out.println("Transaction rolled back!");
                }
            } catch (SQLException ex) {
                System.out.println("Rollback failed: " + ex.getMessage());
            }

            System.out.println("Error: " + e.getMessage());

        } finally {

            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Connection closing error: " + e.getMessage());
            }

            sc.close();
        }
    }
}
