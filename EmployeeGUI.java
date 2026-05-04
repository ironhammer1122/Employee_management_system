package EmployeeSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EmployeeGUI {
    public EmployeeGUI() {
        JFrame frame = new JFrame("Employee Management System");
        frame.setSize(600, 200);
        frame.setLayout(new FlowLayout());

        JButton addBtn = new JButton("Add Employee");
        frame.add(addBtn);

        JButton delBtn = new JButton("Delete Employee");
        frame.add(delBtn);

        JButton searchBtn = new JButton("Search Employee");
        frame.add(searchBtn);

        JButton updateBtn = new JButton("Update Employee");
        frame.add(updateBtn);

        JButton viewBtn = new JButton("View Employees");
        frame.add(viewBtn);

        EmployeeManager em = new EmployeeManager();

        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(JOptionPane.showInputDialog("Enter ID: "));
                    String name = JOptionPane.showInputDialog("Enter Name:");
                    int age = Integer.parseInt(JOptionPane.showInputDialog("Enter Age:"));
                    String gender = JOptionPane.showInputDialog("Enter Gender:");
                    String phone = JOptionPane.showInputDialog("Enter Phone:");
                    String email = JOptionPane.showInputDialog("Enter Email:");
                    String address = JOptionPane.showInputDialog("Enter Address:");
                    String dept = JOptionPane.showInputDialog("Enter Department:");
                    String desig = JOptionPane.showInputDialog("Enter Designation:");
                    double salary = Double.parseDouble(JOptionPane.showInputDialog("Enter Salary:"));
                    String doj = JOptionPane.showInputDialog("Enter Date of Joining:");
                    Employee emp = new Employee(id, name, age, gender, phone, email, address, dept, desig, salary, doj);
                    em.addEmployee(emp);
                    FileHandler.saveEmployee(emp);
                    JOptionPane.showMessageDialog(frame, "Employee added successfully!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid input");
                }
            }
        });

        delBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(JOptionPane.showInputDialog("Enter employee ID to be deleted: "));
                    em.deleteEmployee(id);
                    JOptionPane.showMessageDialog(frame, "Employee deleted successfully!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Error deleting employee");
                }
            }
        });

        searchBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(JOptionPane.showInputDialog("Enter employee ID to search: "));

                    Employee emp = em.searchEmployee(id);

                    if (emp != null) {
                        JOptionPane.showMessageDialog(frame,
                                "ID: " + emp.empId +
                                        "\nName: " + emp.name +
                                        "\nAge: " + emp.age +
                                        "\nGender: " + emp.gender +
                                        "\nPhone: " + emp.phone +
                                        "\nEmail: " + emp.email +
                                        "\nAddress: " + emp.address +
                                        "\nDepartment: " + emp.department +
                                        "\nDesignation: " + emp.designation +
                                        "\nSalary: " + emp.salary +
                                        "\nDate of Joining: " + emp.dateofJoining);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Employee not found!");
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Error searching employee");
                }
            }
        });
        
        viewBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    em.viewAllEmployees();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Error retrieving employees");
                }
            }
        });
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}