// ============================================================
// Subclass: Developer  (extends Employee, implements Payable)
// Demonstrates: Inheritance, Interface implementation
// ============================================================

public class Developer extends Employee implements Payable {

    private String programmingLanguage;  // Extra field for Developer
    private int    experienceYears;

    // Constructor calling super (parent) constructor
    public Developer(int empId, String name, String email,
                     String department, double basicSalary,
                     String programmingLanguage, int experienceYears) {
        super(empId, name, email, department, basicSalary, "Developer");
        this.programmingLanguage = programmingLanguage;
        this.experienceYears     = experienceYears;
    }

    public String getProgrammingLanguage() { return programmingLanguage; }
    public int    getExperienceYears()     { return experienceYears; }

    // ---- Payable interface methods ----

    @Override
    public double calculateSalary() {
        // HRA = 20%, DA = 15%, Transport = 5% of basic
        double hra       = getBasicSalary() * 0.20;
        double da        = getBasicSalary() * 0.15;
        double transport = getBasicSalary() * 0.05;
        return getBasicSalary() + hra + da + transport;
    }

    @Override
    public double calculateBonus(int performanceRating) {
        // Bonus: 10% per rating point of basic salary
        return getBasicSalary() * 0.10 * performanceRating;
    }

    @Override
    public void displaySalarySlip() {
        double basic     = getBasicSalary();
        double hra       = basic * 0.20;
        double da        = basic * 0.15;
        double transport = basic * 0.05;
        double gross     = calculateSalary();
        double pf        = basic * 0.12;   // PF deduction
        double net       = gross - pf;

        System.out.println("========== SALARY SLIP (Developer) ==========");
        System.out.println("Name         : " + getName());
        System.out.println("Language     : " + programmingLanguage);
        System.out.printf ("Basic Salary : Rs. %8.2f%n", basic);
        System.out.printf ("HRA (20%%)   : Rs. %8.2f%n", hra);
        System.out.printf ("DA  (15%%)   : Rs. %8.2f%n", da);
        System.out.printf ("Transport    : Rs. %8.2f%n", transport);
        System.out.println("----------------------------------------------");
        System.out.printf ("Gross Salary : Rs. %8.2f%n", gross);
        System.out.printf ("PF (12%%)    : Rs. %8.2f%n", pf);
        System.out.println("----------------------------------------------");
        System.out.printf ("Net Salary   : Rs. %8.2f%n", net);
        System.out.println("==============================================");
    }

    // Override displayInfo to show extra Developer details
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Language     : " + programmingLanguage);
        System.out.println("Experience   : " + experienceYears + " years");
        System.out.println("Type         : Developer");
        System.out.println("----------------------------------------");
    }
}
