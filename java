import java.sql.*;

public class FetchEmployeeData {
    public static void main(String[] args) {
        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // Step 1: Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish Connection
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "root", "password");

            // Step 3: Create Statement
            stmt = con.createStatement();

            // Step 4: Execute Query
            rs = stmt.executeQuery("SELECT EmpID, Name, Salary FROM Employee");

            // Step 5: Display Records
            System.out.println("EmpID\tName\tSalary");
            while (rs.next()) {
                System.out.println(rs.getInt("EmpID") + "\t" + rs.getString("Name") + "\t" + rs.getDouble("Salary"));
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}

