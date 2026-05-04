package EmployeeSystem;

import java.sql.SQLException;

public class EmployeeManager {

    DatabaseManager db;

    public EmployeeManager() {
        db = new DatabaseManager();
    }
    public void addEmployee(Employee e) {
        try {
            if (e.salary < 0) {
                throw new InvalidSalaryException("Salary cannot be negative.");
            }

            if (e.name == null || e.name.isEmpty()) {
                throw new InvalidInputException("Invalid employee name.");
            }

            db.insertEmployee(e);
            System.out.println("Employee added successfully!");

        } catch (InvalidSalaryException | InvalidInputException | SQLException ex) {
            System.out.println("Error adding employee");
        }
    }
    public void viewAllEmployees() {
        try {
            db.displayAllEmployees();
        } catch (SQLException e) {
            System.out.println("Error retrieving employees");
        }
    }
    public Employee searchEmployee(int empId) {
        try {
            Employee e = db.searchEmployee(empId);

            if (e != null) {
                return e; 
            } else {
                System.out.println("Employee not found!");
                return null;
            }

        } catch (SQLException ex) {
            System.out.println("Error searching employee");
            return null;
        }
    }
    public boolean deleteEmployee(int empId) {
        try {
            boolean deleted = db.deleteEmployee(empId);

            if (deleted) {
                System.out.println("Employee deleted successfully!");
                return true;
            } else {
                System.out.println("Employee not found!");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Error deleting employee");
            return false;
        }
    }
}