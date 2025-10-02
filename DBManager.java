import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBManager {
    // NOTE: Change these constants to match your database configuration
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/employeedb";
    private static final String USER = "your_db_username"; // e.g., root
    private static final String PASSWORD = "your_db_password"; 

    // --- Utility Method for Connection ---
    private Connection getConnection() throws SQLException {
        try {
            // Optional: Register the JDBC driver (less necessary in modern Java)
            // Class.forName("com.mysql.cj.jdbc.Driver"); // For MySQL
            // Class.forName("org.postgresql.Driver");   // For PostgreSQL
            
            return DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.err.println("Database connection failed!");
            e.printStackTrace();
            throw e;
        }
    }

    // --- C - CREATE (Add Employee) ---
    public void addEmployee(String name, String position, double salary) {
        String SQL = "INSERT INTO employees (name, position, salary) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SQL)) {
            
            pstmt.setString(1, name);
            pstmt.setString(2, position);
            pstmt.setDouble(3, salary);
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✅ Employee added successfully: " + name);
            }
        } catch (SQLException e) {
            System.err.println("Error adding employee: " + e.getMessage());
        }
    }

    // --- R - READ (View All Employees) ---
    public void viewAllEmployees() {
        String SQL = "SELECT id, name, position, salary FROM employees ORDER BY id";
        System.out.println("\n--- All Employees ---");
        boolean found = false;

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SQL)) {

            while (rs.next()) {
                found = true;
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String position = rs.getString("position");
                double salary = rs.getDouble("salary");
                
                System.out.printf("ID: %-4d Name: %-20s Position: %-20s Salary: $%.2f%n", 
                                  id, name, position, salary);
            }
        } catch (SQLException e) {
            System.err.println("Error viewing employees: " + e.getMessage());
        }

        if (!found) {
             System.out.println("No employees found in the database.");
        }
        System.out.println("---------------------\n");
    }

    // --- U - UPDATE (Update Employee Salary) ---
    public void updateEmployeeSalary(int id, double newSalary) {
        String SQL = "UPDATE employees SET salary = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SQL)) {
            
            pstmt.setDouble(1, newSalary);
            pstmt.setInt(2, id);
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✅ Employee ID " + id + " salary updated to $" + newSalary);
            } else {
                System.out.println("❌ Update failed. Employee with ID " + id + " not found.");
            }
        } catch (SQLException e) {
            System.err.println("Error updating employee: " + e.getMessage());
        }
    }

    // --- D - DELETE (Delete Employee) ---
    public void deleteEmployee(int id) {
        String SQL = "DELETE FROM employees WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SQL)) {
            
            pstmt.setInt(1, id);
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✅ Employee ID " + id + " deleted successfully.");
            } else {
                System.out.println("❌ Deletion failed. Employee with ID " + id + " not found.");
            }
        } catch (SQLException e) {
            System.err.println("Error deleting employee: " + e.getMessage());
        }
    }
}
