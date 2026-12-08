
import java.sql.*;

public class StudentPerformance {

    public static void main(String[] args) {

        try {
            // Database connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_db",
                "root",
                "admin@123"
            );

            // 1. Total number of students
            String q1 = "SELECT COUNT(*) FROM students";
            PreparedStatement ps1 = con.prepareStatement(q1);
            ResultSet rs1 = ps1.executeQuery();

            if (rs1.next()) {
                System.out.println("Total Students: " + rs1.getInt(1));
            }

            // 2. Average marks
            String q2 = "SELECT AVG(marks) FROM students";
            PreparedStatement ps2 = con.prepareStatement(q2);
            ResultSet rs2 = ps2.executeQuery();

            double avg = 0;

            if (rs2.next()) {
                avg = rs2.getDouble(1);
                System.out.println("Average Marks: " + avg);
            }

            // 3. Highest and Lowest marks
            String q3 = "SELECT MAX(marks), MIN(marks) FROM students";
            PreparedStatement ps3 = con.prepareStatement(q3);
            ResultSet rs3 = ps3.executeQuery();

            if (rs3.next()) {
                System.out.println("Highest Marks: " + rs3.getDouble(1));
                System.out.println("Lowest Marks: " + rs3.getDouble(2));
            }

            // 4. Students scoring above average
            String q4 = "SELECT * FROM students WHERE marks > (SELECT AVG(marks) FROM students)";
            PreparedStatement ps4 = con.prepareStatement(q4);
            ResultSet rs4 = ps4.executeQuery();

            System.out.println("\nStudents Above Average:");

            while (rs4.next()) {
                System.out.println(
                    rs4.getInt("student_id") + " " +
                    rs4.getString("student_name") + " " +
                    rs4.getDouble("marks")
                );
            }

            // 5. Department-wise student count
            String q5 = "SELECT department, COUNT(*) AS total FROM students GROUP BY department";
            PreparedStatement ps5 = con.prepareStatement(q5);
            ResultSet rs5 = ps5.executeQuery();

            System.out.println("\nDepartment-wise Student Count:");

            while (rs5.next()) {
                System.out.println(
                    rs5.getString("department") + " : " +
                    rs5.getInt("total")
                );
            }

            // 6. Department-wise average marks
            String q6 = "SELECT department, AVG(marks) AS average FROM students GROUP BY department";
            PreparedStatement ps6 = con.prepareStatement(q6);
            ResultSet rs6 = ps6.executeQuery();

            System.out.println("\nDepartment-wise Average Marks:");

            while (rs6.next()) {
                System.out.println(
                    rs6.getString("department") + " : " +
                    rs6.getDouble("average")
                );
            }

            // Close resources
            rs1.close();
            rs2.close();
            rs3.close();
            rs4.close();
            rs5.close();
            rs6.close();

            ps1.close();
            ps2.close();
            ps3.close();
            ps4.close();
            ps5.close();
            ps6.close();

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
