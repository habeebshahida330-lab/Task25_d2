
import java.sql.*;
import java.util.Scanner;

public class VehicleServiceManagement {

    static final String URL = "jdbc:mysql://localhost:3306/vehicle_db";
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
                System.out.println("\n===== VEHICLE SERVICE MANAGEMENT =====");
                System.out.println("1. Register Vehicle Service");
                System.out.println("2. Display All Service Records");
                System.out.println("3. Search by Vehicle Number");
                System.out.println("4. Update Service Status");
                System.out.println("5. Update Service Charges");
                System.out.println("6. Delete Completed Service Records");
                System.out.println("7. Exit");

                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        registerService();
                        break;

                    case 2:
                        displayServices();
                        break;

                    case 3:
                        searchByVehicleNumber();
                        break;

                    case 4:
                        updateServiceStatus();
                        break;

                    case 5:
                        updateServiceCharges();
                        break;

                    case 6:
                        deleteCompletedServices();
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

    // 1. Register Vehicle Service
    static void registerService() throws SQLException {

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Vehicle Number: ");
        String number = sc.nextLine();

        System.out.print("Enter Vehicle Model: ");
        String model = sc.nextLine();

        System.out.print("Enter Service Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Service Charge: ");
        double charge = Double.parseDouble(sc.nextLine());

        String status = "Pending";

        String sql = "INSERT INTO vehicle_services " +
                "(customer_name, vehicle_number, vehicle_model, " +
                "service_type, service_charge, service_status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, name);
        ps.setString(2, number);
        ps.setString(3, model);
        ps.setString(4, type);
        ps.setDouble(5, charge);
        ps.setString(6, status);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Vehicle Service Registered Successfully!");
        }

        ps.close();
    }

    // 2. Display All Service Records
    static void displayServices() throws SQLException {

        String sql = "SELECT * FROM vehicle_services";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        System.out.println("\n===== ALL VEHICLE SERVICE RECORDS =====");

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println("Service ID: " + rs.getInt("service_id"));
            System.out.println("Customer Name: " + rs.getString("customer_name"));
            System.out.println("Vehicle Number: " + rs.getString("vehicle_number"));
            System.out.println("Vehicle Model: " + rs.getString("vehicle_model"));
            System.out.println("Service Type: " + rs.getString("service_type"));
            System.out.println("Service Charge: " + rs.getDouble("service_charge"));
            System.out.println("Service Status: " + rs.getString("service_status"));
            System.out.println("-------------------------------");
        }

        if (!found) {
            System.out.println("No Service Records Found!");
        }

        rs.close();
        st.close();
    }

    // 3. Search by Vehicle Number
    static void searchByVehicleNumber() throws SQLException {

        System.out.print("Enter Vehicle Number: ");
        String number = sc.nextLine();

        String sql = "SELECT * FROM vehicle_services WHERE vehicle_number = ?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, number);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("\nVehicle Service Found!");
            System.out.println("Service ID: " + rs.getInt("service_id"));
            System.out.println("Customer Name: " + rs.getString("customer_name"));
            System.out.println("Vehicle Number: " + rs.getString("vehicle_number"));
            System.out.println("Vehicle Model: " + rs.getString("vehicle_model"));
            System.out.println("Service Type: " + rs.getString("service_type"));
            System.out.println("Service Charge: " + rs.getDouble("service_charge"));
            System.out.println("Service Status: " + rs.getString("service_status"));

        } else {
            System.out.println("Vehicle Number Not Found!");
        }

        rs.close();
        ps.close();
    }

    // 4. Update Service Status
    static void updateServiceStatus() throws SQLException {

        System.out.print("Enter Service ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter New Service Status: ");
        String status = sc.nextLine();

        String sql = "UPDATE vehicle_services " +
                "SET service_status = ? WHERE service_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, status);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Service Status Updated Successfully!");
        } else {
            System.out.println("Service ID Not Found!");
        }

        ps.close();
    }

    // 5. Update Service Charges
    static void updateServiceCharges() throws SQLException {

        System.out.print("Enter Service ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter New Service Charge: ");
        double charge = Double.parseDouble(sc.nextLine());

        String sql = "UPDATE vehicle_services " +
                "SET service_charge = ? WHERE service_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, charge);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Service Charge Updated Successfully!");
        } else {
            System.out.println("Service ID Not Found!");
        }

        ps.close();
    }

    // 6. Delete Completed Service Records
    static void deleteCompletedServices() throws SQLException {

        String sql = "DELETE FROM vehicle_services " +
                "WHERE service_status = 'Completed'";

        PreparedStatement ps = con.prepareStatement(sql);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println(rows + " Completed Service Record(s) Deleted Successfully!");
        } else {
            System.out.println("No Completed Service Records Found!");
        }

        ps.close();
    }
}
