// ============================================================
// Base Class: Employee
// Demonstrates: Classes & Objects, Encapsulation
// ============================================================

public class Employee {

    // Private fields (Encapsulation)
    private int empId;
    private String name;
    private String email;
    private String department;
    private double basicSalary;
    private String designation;

    // Default constructor
    public Employee() {}

    // Parameterized constructor
    public Employee(int empId, String name, String email,
                    String department, double basicSalary, String designation) {
        this.empId       = empId;
        this.name        = name;
        this.email       = email;
        this.department  = department;
        this.basicSalary = basicSalary;
        this.designation = designation;
    }

    // ---------- Getters ----------
    public int    getEmpId()       { return empId; }
    public String getName()        { return name; }
    public String getEmail()       { return email; }
    public String getDepartment()  { return department; }
    public double getBasicSalary() { return basicSalary; }
    public String getDesignation() { return designation; }

    // ---------- Setters ----------
    public void setEmpId(int empId)            { this.empId = empId; }
    public void setName(String name)           { this.name = name; }
    public void setEmail(String email)         { this.email = email; }
    public void setDepartment(String dept)     { this.department = dept; }
    public void setBasicSalary(double salary)  { this.basicSalary = salary; }
    public void setDesignation(String desig)   { this.designation = desig; }

    // Display basic info — can be overridden by subclasses (Polymorphism)
    public void displayInfo() {
        System.out.println("----------------------------------------");
        System.out.println("Employee ID  : " + empId);
        System.out.println("Name         : " + name);
        System.out.println("Designation  : " + designation);
        System.out.println("Department   : " + department);
        System.out.println("Email        : " + email);
        System.out.printf ("Basic Salary : Rs. %.2f%n", basicSalary);
    }

    // Convert to CSV line for file storage
    public String toCSV() {
        return empId + "," + name + "," + email + "," +
               department + "," + basicSalary + "," + designation;
    }

    @Override
    public String toString() {
        return "ID:" + empId + " | " + name + " | " + designation +
               " | " + department + " | Rs." + basicSalary;
    }
}
