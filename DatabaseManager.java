package EmployeeSystem;

import java.sql.*;

public class DatabaseManager {
    String url = "jdbc:mysql://localhost:3306/employee_db";
    String user = "root";
    String password = "Yash@2214";
    
   public Connection connectDB() throws SQLException {
    return DriverManager.getConnection(url, user, password);
}

    public void insertEmployee(Employee e) throws SQLException{
        String query = "INSERT INTO employees (emp_id, name, age, gender, phone, email, address, department, designation, salary, date_of_joining) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try(Connection con = connectDB();
            PreparedStatement ps = con.prepareStatement(query)){
                ps.setInt(1,e.empId);
                ps.setString(2,e.name);
                ps.setInt(3, e.age);
                ps.setString(4,e.gender);
                ps.setString(5,e.phone);
                ps.setString(6,e.email);
                ps.setString(7,e.address);
                ps.setString(8,e.department);
                ps.setString(9,e.designation);
                ps.setDouble(10,e.salary);
                ps.setString(11,e.dateofJoining);
                ps.executeUpdate();
            }
    }

    public void displayAllEmployees() throws SQLException{
        String query = "SELECT emp_id, name, age, gender, phone, email, address, department, designation, salary, date_of_joining FROM employees";
        try(Connection con = connectDB();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query)) {
                while(rs.next()){
                    System.out.println("ID: "+rs.getInt("emp_id"));
                    System.out.println("Name: "+rs.getString("name"));
                    System.out.println("Age: "+rs.getInt("age"));
                    System.out.println("Gender: "+rs.getString("gender"));
                    System.out.println("Phone: "+rs.getString("phone"));
                    System.out.println("Email: "+rs.getString("email"));
                    System.out.println("Address: "+rs.getString("address"));
                    System.out.println("Department: "+rs.getString("department"));
                    System.out.println("Designation: "+rs.getString("designation"));
                    System.out.println("Salary: "+rs.getDouble("salary"));
                    System.out.println("Date of Joining: "+rs.getString("date_of_joining"));
                }
            }
    }

    public Employee searchEmployee(int empId) throws SQLException{
        String query = "SELECT emp_id, name, age, gender, phone, email, address, department, designation, salary, date_of_joining FROM employees WHERE emp_id = ?";
        try(Connection con = connectDB();
            PreparedStatement ps = con.prepareStatement(query)) {
                ps.setInt(1, empId);
                ResultSet rs = ps.executeQuery();
                if(rs.next()){
                    return new Employee(
                        rs.getInt("emp_id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("address"),
                        rs.getString("department"),
                        rs.getString("designation"),
                        rs.getDouble("salary"),
                        rs.getString("date_of_joining")
                    );
                }
            }
            return null;
    }

    public boolean deleteEmployee(int empId) throws SQLException{
        String query = "DELETE FROM employees where emp_id = ?";
        try(Connection con = connectDB();
            PreparedStatement ps = con.prepareStatement(query)){
                ps.setInt(1, empId);
                int rows = ps.executeUpdate();
                return rows > 0;
            }
    }
}
