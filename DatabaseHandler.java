// ============================================================
// JDBC Database Handler
// Demonstrates: JDBC connectivity with MySQL
// Database: employee_db
// ============================================================

import java.sql.*;
import java.util.*;

public class DatabaseHandler {

    // ---- Connection settings — change if needed ----
    private static final String URL      = "jdbc:mysql://localhost:3306/employee_db";
    private static final String USER     = "root";      // your MySQL username
    private static final String PASSWORD = "your_password";   // your MySQL password

    // ---- Get a connection to the database ----
    private static Connection getConnection() throws SQLException {
        try {
            // Load MySQL JDBC Driver (needed for older setups)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("[DB Error] MySQL JDBC Driver not found. Add mysql-connector.jar");
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // ---- INSERT one employee into database ----
    public static void insertEmployee(Employee emp) {
        String sql = "INSERT INTO employees (emp_id, name, email, department, " +
                     "basic_salary, designation, emp_type) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, emp.getEmpId());
            ps.setString(2, emp.getName());
            ps.setString(3, emp.getEmail());
            ps.setString(4, emp.getDepartment());
            ps.setDouble(5, emp.getBasicSalary());
            ps.setString(6, emp.getDesignation());

            // Determine type
            String type = "Employee";
            if      (emp instanceof Developer) type = "Developer";
            else if (emp instanceof Manager)   type = "Manager";
            else if (emp instanceof Tester)    type = "Tester";
            ps.setString(7, type);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("[DB] Employee inserted successfully. ID: " + emp.getEmpId());
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("[DB Error] Employee with ID " + emp.getEmpId() + " already exists!");
        } catch (SQLException e) {
            System.out.println("[DB Error] Insert failed: " + e.getMessage());
        }
    }

    // ---- FETCH all employees from database ----
    public static void fetchAllEmployees() {
        String sql = "SELECT * FROM employees ORDER BY emp_id";

        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs   = stmt.executeQuery(sql)) {

            System.out.println("============================================================");
            System.out.printf("%-6s %-20s %-15s %-12s %-10s%n",
                    "ID", "Name", "Department", "Designation", "Salary");
            System.out.println("------------------------------------------------------------");

            int count = 0;
            while (rs.next()) {
                System.out.printf("%-6d %-20s %-15s %-12s Rs.%-8.2f%n",
                        rs.getInt("emp_id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getString("designation"),
                        rs.getDouble("basic_salary"));
                count++;
            }

            System.out.println("============================================================");
            System.out.println("Total records in DB: " + count);

        } catch (SQLException e) {
            System.out.println("[DB Error] Fetch failed: " + e.getMessage());
        }
    }

    // ---- FETCH employee by ID ----
    public static void fetchEmployeeById(int empId) {
        String sql = "SELECT * FROM employees WHERE emp_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("---- Employee from Database ----");
                System.out.println("ID         : " + rs.getInt("emp_id"));
                System.out.println("Name       : " + rs.getString("name"));
                System.out.println("Email      : " + rs.getString("email"));
                System.out.println("Department : " + rs.getString("department"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.printf ("Salary     : Rs. %.2f%n", rs.getDouble("basic_salary"));
                System.out.println("Type       : " + rs.getString("emp_type"));
            } else {
                System.out.println("[DB] No employee found with ID: " + empId);
            }

        } catch (SQLException e) {
            System.out.println("[DB Error] " + e.getMessage());
        }
    }

    // ---- DELETE employee from DB ----
    public static void deleteEmployeeFromDB(int empId) {
        String sql = "DELETE FROM employees WHERE emp_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            int rows = ps.executeUpdate();

            if (rows > 0) System.out.println("[DB] Employee deleted from DB. ID: " + empId);
            else          System.out.println("[DB] No record found with ID: " + empId);

        } catch (SQLException e) {
            System.out.println("[DB Error] Delete failed: " + e.getMessage());
        }
    }

    // ---- Test if DB connection works ----
    public static boolean testConnection() {
        try (Connection con = getConnection()) {
            System.out.println("[DB] Connection to MySQL successful!");
            return true;
        } catch (SQLException e) {
            System.out.println("[DB] Cannot connect to MySQL: " + e.getMessage());
            System.out.println("[DB] Tip: Make sure MySQL is running and credentials are correct.");
            return false;
        }
    }
}
