// ============================================================
// Subclass: Manager  (extends Employee, implements Payable)
// Demonstrates: Inheritance, Polymorphism
// ============================================================

public class Manager extends Employee implements Payable {

    private int    teamSize;      // How many employees this manager handles
    private String projectName;

    public Manager(int empId, String name, String email,
                   String department, double basicSalary,
                   int teamSize, String projectName) {
        super(empId, name, email, department, basicSalary, "Manager");
        this.teamSize    = teamSize;
        this.projectName = projectName;
    }

    public int    getTeamSize()    { return teamSize; }
    public String getProjectName() { return projectName; }

    // ---- Payable interface methods ----

    @Override
    public double calculateSalary() {
        // Managers get higher HRA 30%, DA 20%, and a management allowance 10%
        double hra        = getBasicSalary() * 0.30;
        double da         = getBasicSalary() * 0.20;
        double mgmtAllow  = getBasicSalary() * 0.10;
        return getBasicSalary() + hra + da + mgmtAllow;
    }

    @Override
    public double calculateBonus(int performanceRating) {
        // Managers get 15% per rating point
        return getBasicSalary() * 0.15 * performanceRating;
    }

    @Override
    public void displaySalarySlip() {
        double basic    = getBasicSalary();
        double hra      = basic * 0.30;
        double da       = basic * 0.20;
        double mgmt     = basic * 0.10;
        double gross    = calculateSalary();
        double pf       = basic * 0.12;
        double net      = gross - pf;

        System.out.println("========== SALARY SLIP (Manager) ==========");
        System.out.println("Name         : " + getName());
        System.out.println("Project      : " + projectName);
        System.out.printf ("Basic Salary : Rs. %8.2f%n", basic);
        System.out.printf ("HRA (30%%)   : Rs. %8.2f%n", hra);
        System.out.printf ("DA  (20%%)   : Rs. %8.2f%n", da);
        System.out.printf ("Mgmt Allow   : Rs. %8.2f%n", mgmt);
        System.out.println("----------------------------------------------");
        System.out.printf ("Gross Salary : Rs. %8.2f%n", gross);
        System.out.printf ("PF (12%%)    : Rs. %8.2f%n", pf);
        System.out.println("----------------------------------------------");
        System.out.printf ("Net Salary   : Rs. %8.2f%n", net);
        System.out.println("==============================================");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Team Size    : " + teamSize);
        System.out.println("Project      : " + projectName);
        System.out.println("Type         : Manager");
        System.out.println("----------------------------------------");
    }
}
