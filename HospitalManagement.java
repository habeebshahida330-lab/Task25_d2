
import java.sql.*;
import java.util.Scanner;

public class HospitalManagement {

    static final String URL =
        "jdbc:mysql://localhost:3306/hospital_db";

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

                System.out.println("\n===== HOSPITAL MANAGEMENT =====");
                System.out.println("1. Register New Patient");
                System.out.println("2. Display All Patients");
                System.out.println("3. Search Patient By ID");
                System.out.println("4. Update Doctor and Fee");
                System.out.println("5. Delete Patient");
                System.out.println("6. Display Patients By Doctor");
                System.out.println("7. Exit");

                System.out.print("Enter Your Choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        registerPatient(con);
                        break;

                    case 2:
                        displayPatients(con);
                        break;

                    case 3:
                        searchPatient(con);
                        break;

                    case 4:
                        updatePatient(con);
                        break;

                    case 5:
                        deletePatient(con);
                        break;

                    case 6:
                        displayByDoctor(con);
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

    // 1. Register New Patient
    static void registerPatient(Connection con)
            throws SQLException {

        String query = "INSERT INTO patients " +
            "(patient_name, age, disease, doctor_name, consultation_fee) " +
            "VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(query);

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        String doctor = sc.nextLine();

        System.out.print("Enter Consultation Fee: ");
        double fee = Double.parseDouble(sc.nextLine());

        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, disease);
        ps.setString(4, doctor);
        ps.setDouble(5, fee);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Patient Registered Successfully!");
        } else {
            System.out.println("Patient Registration Failed!");
        }

        ps.close();
    }

    // 2. Display All Patients
    static void displayPatients(Connection con)
            throws SQLException {

        String query = "SELECT * FROM patients";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(query);

        System.out.println("\n===== ALL PATIENT RECORDS =====");

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println("\nPatient ID: " +
                rs.getInt("patient_id"));

            System.out.println("Patient Name: " +
                rs.getString("patient_name"));

            System.out.println("Age: " +
                rs.getInt("age"));

            System.out.println("Disease: " +
                rs.getString("disease"));

            System.out.println("Doctor Name: " +
                rs.getString("doctor_name"));

            System.out.println("Consultation Fee: " +
                rs.getDouble("consultation_fee"));
        }

        if (!found) {
            System.out.println("No Patient Records Found!");
        }

        rs.close();
        st.close();
    }

    // 3. Search Patient By ID
    static void searchPatient(Connection con)
            throws SQLException {

        System.out.print("Enter Patient ID: ");
        int id = Integer.parseInt(sc.nextLine());

        String query =
            "SELECT * FROM patients WHERE patient_id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("\n===== PATIENT DETAILS =====");

            System.out.println("Patient ID: " +
                rs.getInt("patient_id"));

            System.out.println("Patient Name: " +
                rs.getString("patient_name"));

            System.out.println("Age: " +
                rs.getInt("age"));

            System.out.println("Disease: " +
                rs.getString("disease"));

            System.out.println("Doctor Name: " +
                rs.getString("doctor_name"));

            System.out.println("Consultation Fee: " +
                rs.getDouble("consultation_fee"));

        } else {

            System.out.println("Patient Not Found!");
        }

        rs.close();
        ps.close();
    }

    // 4. Update Doctor Name and Consultation Fee
    static void updatePatient(Connection con)
            throws SQLException {

        System.out.print("Enter Patient ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter New Doctor Name: ");
        String doctor = sc.nextLine();

        System.out.print("Enter New Consultation Fee: ");
        double fee = Double.parseDouble(sc.nextLine());

        String query = "UPDATE patients SET doctor_name = ?, " +
            "consultation_fee = ? WHERE patient_id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, doctor);
        ps.setDouble(2, fee);
        ps.setInt(3, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Patient Details Updated Successfully!");
        } else {
            System.out.println("Patient ID Not Found!");
        }

        ps.close();
    }

    // 5. Delete Patient
    static void deletePatient(Connection con)
            throws SQLException {

        System.out.print("Enter Patient ID to Delete: ");
        int id = Integer.parseInt(sc.nextLine());

        String query =
            "DELETE FROM patients WHERE patient_id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        System.out.println("Affected Rows: " + rows);

        if (rows > 0) {
            System.out.println("Patient Deleted Successfully!");
        } else {
            System.out.println("Patient ID Not Found!");
        }

        ps.close();
    }

    // 6. Display Patients By Doctor Name
    static void displayByDoctor(Connection con)
            throws SQLException {

        System.out.print("Enter Doctor Name: ");
        String doctor = sc.nextLine();

        String query =
            "SELECT * FROM patients WHERE doctor_name = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, doctor);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n===== PATIENTS TREATED BY " +
            doctor.toUpperCase() + " =====");

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println("\nPatient ID: " +
                rs.getInt("patient_id"));

            System.out.println("Patient Name: " +
                rs.getString("patient_name"));

            System.out.println("Age: " +
                rs.getInt("age"));

            System.out.println("Disease: " +
                rs.getString("disease"));

            System.out.println("Doctor Name: " +
                rs.getString("doctor_name"));

            System.out.println("Consultation Fee: " +
                rs.getDouble("consultation_fee"));
        }

        if (!found) {
            System.out.println("No Patients Found for This Doctor!");
        }

        rs.close();
        ps.close();
    }
}
