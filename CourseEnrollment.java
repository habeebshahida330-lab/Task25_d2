
import java.sql.*;
import java.util.Scanner;

public class CourseEnrollment {

    static final String URL = "jdbc:mysql://localhost:3306/course_db";
    static final String USER = "root";
    static final String PASSWORD = "admin@123";

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            con = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n===== ONLINE COURSE ENROLLMENT =====");
                System.out.println("1. Insert Enrollment");
                System.out.println("2. Display All Enrollments");
                System.out.println("3. Search Enrollment by Email");
                System.out.println("4. Update Amount Paid");
                System.out.println("5. Delete Enrollment");
                System.out.println("6. Display Students with Pending Fees");
                System.out.println("7. Exit");

                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        insertEnrollment();
                        break;

                    case 2:
                        displayEnrollments();
                        break;

                    case 3:
                        searchEnrollment();
                        break;

                    case 4:
                        updateAmountPaid();
                        break;

                    case 5:
                        deleteEnrollment();
                        break;

                    case 6:
                        displayPendingFees();
                        break;

                    case 7:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 7);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 1. Insert Enrollment
    static void insertEnrollment() throws SQLException {

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Course Name: ");
        String course = sc.nextLine();

        System.out.print("Enter Course Fee: ");
        double fee = Double.parseDouble(sc.nextLine());

        System.out.print("Enter Amount Paid: ");
        double paid = Double.parseDouble(sc.nextLine());

        String status = (paid >= fee) ? "Paid" : "Pending";

        String sql = "INSERT INTO enrollments " +
                "(student_name, email, course_name, course_fee, amount_paid, status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, name);
        ps.setString(2, email);
        ps.setString(3, course);
        ps.setDouble(4, fee);
        ps.setDouble(5, paid);
        ps.setString(6, status);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Enrollment Added Successfully!");
        }

        ps.close();
    }

    // 2. Display All Enrollments
    static void displayEnrollments() throws SQLException {

        String sql = "SELECT * FROM enrollments";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        System.out.println("\n===== ENROLLMENT DETAILS =====");

        while (rs.next()) {
            System.out.println("Enrollment ID: " + rs.getInt("enrollment_id"));
            System.out.println("Student Name: " + rs.getString("student_name"));
            System.out.println("Email: " + rs.getString("email"));
            System.out.println("Course Name: " + rs.getString("course_name"));
            System.out.println("Course Fee: " + rs.getDouble("course_fee"));
            System.out.println("Amount Paid: " + rs.getDouble("amount_paid"));
            System.out.println("Status: " + rs.getString("status"));
            System.out.println("-----------------------------");
        }

        rs.close();
        st.close();
    }

    // 3. Search Enrollment by Email
    static void searchEnrollment() throws SQLException {

        System.out.print("Enter Email to Search: ");
        String email = sc.nextLine();

        String sql = "SELECT * FROM enrollments WHERE email = ?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, email);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("\nEnrollment Found!");
            System.out.println("Enrollment ID: " + rs.getInt("enrollment_id"));
            System.out.println("Student Name: " + rs.getString("student_name"));
            System.out.println("Email: " + rs.getString("email"));
            System.out.println("Course Name: " + rs.getString("course_name"));
            System.out.println("Course Fee: " + rs.getDouble("course_fee"));
            System.out.println("Amount Paid: " + rs.getDouble("amount_paid"));
            System.out.println("Status: " + rs.getString("status"));
        } else {
            System.out.println("Enrollment Not Found!");
        }

        rs.close();
        ps.close();
    }

    // 4. Update Amount Paid
    static void updateAmountPaid() throws SQLException {

        System.out.print("Enter Enrollment ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter New Amount Paid: ");
        double paid = Double.parseDouble(sc.nextLine());

        String sql = "UPDATE enrollments SET amount_paid = ?, " +
                "status = CASE WHEN ? >= course_fee THEN 'Paid' ELSE 'Pending' END " +
                "WHERE enrollment_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, paid);
        ps.setDouble(2, paid);
        ps.setInt(3, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Amount Paid Updated Successfully!");
        } else {
            System.out.println("Enrollment ID Not Found!");
        }

        ps.close();
    }

    // 5. Delete Enrollment
    static void deleteEnrollment() throws SQLException {

        System.out.print("Enter Enrollment ID to Delete: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "DELETE FROM enrollments WHERE enrollment_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Enrollment Deleted Successfully!");
        } else {
            System.out.println("Enrollment ID Not Found!");
        }

        ps.close();
    }

    // 6. Display Students with Pending Fees
    static void displayPendingFees() throws SQLException {

        String sql = "SELECT * FROM enrollments WHERE amount_paid < course_fee";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        System.out.println("\n===== STUDENTS WITH PENDING FEES =====");

        boolean found = false;

        while (rs.next()) {
            found = true;

            double fee = rs.getDouble("course_fee");
            double paid = rs.getDouble("amount_paid");
            double pending = fee - paid;

            System.out.println("Student Name: " + rs.getString("student_name"));
            System.out.println("Email: " + rs.getString("email"));
            System.out.println("Course Name: " + rs.getString("course_name"));
            System.out.println("Course Fee: " + fee);
            System.out.println("Amount Paid: " + paid);
            System.out.println("Pending Amount: " + pending);
            System.out.println("-----------------------------");
        }

        if (!found) {
            System.out.println("No Students Have Pending Fees!");
        }

        rs.close();
        st.close();
    }
}
