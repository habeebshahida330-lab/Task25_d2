
import java.sql.*;
import java.util.Scanner;
import java.math.BigDecimal;

public class BankManagement {

    static final String URL =
        "jdbc:mysql://localhost:3306/bank_db";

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

                System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
                System.out.println("1. Create New Account");
                System.out.println("2. Display All Accounts");
                System.out.println("3. Search Account");
                System.out.println("4. Deposit Money");
                System.out.println("5. Withdraw Money");
                System.out.println("6. Exit");

                System.out.print("Enter Your Choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        createAccount(con);
                        break;

                    case 2:
                        displayAccounts(con);
                        break;

                    case 3:
                        searchAccount(con);
                        break;

                    case 4:
                        depositMoney(con);
                        break;

                    case 5:
                        withdrawMoney(con);
                        break;

                    case 6:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 6);

            con.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }

        sc.close();
    }

    // 1. Create New Account
    static void createAccount(Connection con)
            throws SQLException {

        String query = "INSERT INTO accounts " +
            "(account_holder, account_number, balance) " +
            "VALUES (?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(query)) {

            System.out.print("Enter Account Holder Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Account Number: ");
            String number = sc.nextLine();

            System.out.print("Enter Initial Balance: ");
            BigDecimal balance = new BigDecimal(sc.nextLine());

            if (balance.compareTo(BigDecimal.ZERO) < 0) {
                System.out.println("Balance Cannot Be Negative!");
                return;
            }

            ps.setString(1, name);
            ps.setString(2, number);
            ps.setBigDecimal(3, balance);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Account Created Successfully!");
            }

        } catch (SQLIntegrityConstraintViolationException e) {

            System.out.println("Account Number Already Exists!");
        }
    }

    // 2. Display All Accounts
    static void displayAccounts(Connection con)
            throws SQLException {

        String query = "SELECT * FROM accounts";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            System.out.println("\n===== ALL BANK ACCOUNTS =====");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nAccount ID: " +
                    rs.getInt("account_id"));

                System.out.println("Account Holder: " +
                    rs.getString("account_holder"));

                System.out.println("Account Number: " +
                    rs.getString("account_number"));

                System.out.println("Balance: " +
                    rs.getBigDecimal("balance"));
            }

            if (!found) {
                System.out.println("No Accounts Found!");
            }
        }
    }

    // 3. Search Account Using Account Number
    static void searchAccount(Connection con)
            throws SQLException {

        System.out.print("Enter Account Number: ");
        String number = sc.nextLine();

        String query =
            "SELECT * FROM accounts WHERE account_number = ?";

        try (PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, number);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\n===== ACCOUNT DETAILS =====");

                    System.out.println("Account ID: " +
                        rs.getInt("account_id"));

                    System.out.println("Account Holder: " +
                        rs.getString("account_holder"));

                    System.out.println("Account Number: " +
                        rs.getString("account_number"));

                    System.out.println("Balance: " +
                        rs.getBigDecimal("balance"));

                } else {

                    System.out.println("Account Not Found!");
                }
            }
        }
    }

    // 4. Deposit Money
    static void depositMoney(Connection con)
            throws SQLException {

        System.out.print("Enter Account Number: ");
        String number = sc.nextLine();

        System.out.print("Enter Deposit Amount: ");
        BigDecimal amount = new BigDecimal(sc.nextLine());

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Enter a Valid Deposit Amount!");
            return;
        }

        String query =
            "UPDATE accounts SET balance = balance + ? " +
            "WHERE account_number = ?";

        try (PreparedStatement ps = con.prepareStatement(query)) {

            ps.setBigDecimal(1, amount);
            ps.setString(2, number);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Money Deposited Successfully!");
                System.out.println("Deposited Amount: " + amount);
            } else {
                System.out.println("Account Not Found!");
            }
        }
    }

    // 5. Withdraw Money
    static void withdrawMoney(Connection con)
            throws SQLException {

        System.out.print("Enter Account Number: ");
        String number = sc.nextLine();

        System.out.print("Enter Withdrawal Amount: ");
        BigDecimal amount = new BigDecimal(sc.nextLine());

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Enter a Valid Withdrawal Amount!");
            return;
        }

        String query =
            "UPDATE accounts SET balance = balance - ? " +
            "WHERE account_number = ? AND balance >= ?";

        try (PreparedStatement ps = con.prepareStatement(query)) {

            ps.setBigDecimal(1, amount);
            ps.setString(2, number);
            ps.setBigDecimal(3, amount);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Withdrawal Successful!");
                System.out.println("Withdrawn Amount: " + amount);

            } else {

                // Check whether account exists
                String checkQuery =
                    "SELECT balance FROM accounts WHERE account_number = ?";

                try (PreparedStatement checkPs =
                         con.prepareStatement(checkQuery)) {

                    checkPs.setString(1, number);

                    try (ResultSet rs = checkPs.executeQuery()) {

                        if (rs.next()) {
                            System.out.println(
                                "Insufficient Balance! Withdrawal Failed."
                            );
                        } else {
                            System.out.println("Account Not Found!");
                        }
                    }
                }
            }
        }
    }
}
