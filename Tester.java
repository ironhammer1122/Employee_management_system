// ============================================================
// Subclass: Tester  (extends Employee, implements Payable)
// Demonstrates: Inheritance, Polymorphism
// ============================================================

public class Tester extends Employee implements Payable {

    private String testingType;   // Manual / Automation / Performance
    private int    bugsReported;

    public Tester(int empId, String name, String email,
                  String department, double basicSalary,
                  String testingType, int bugsReported) {
        super(empId, name, email, department, basicSalary, "Tester");
        this.testingType  = testingType;
        this.bugsReported = bugsReported;
    }

    public String getTestingType()  { return testingType; }
    public int    getBugsReported() { return bugsReported; }

    // ---- Payable interface methods ----

    @Override
    public double calculateSalary() {
        // Testers: HRA 18%, DA 12%, Skills allowance 8%
        double hra    = getBasicSalary() * 0.18;
        double da     = getBasicSalary() * 0.12;
        double skills = getBasicSalary() * 0.08;
        return getBasicSalary() + hra + da + skills;
    }

    @Override
    public double calculateBonus(int performanceRating) {
        // Bonus also considers bugs reported (reward for quality)
        double baseBonus = getBasicSalary() * 0.08 * performanceRating;
        double bugBonus  = bugsReported * 50.0;  // Rs. 50 per bug reported
        return baseBonus + bugBonus;
    }

    @Override
    public void displaySalarySlip() {
        double basic  = getBasicSalary();
        double hra    = basic * 0.18;
        double da     = basic * 0.12;
        double skills = basic * 0.08;
        double gross  = calculateSalary();
        double pf     = basic * 0.12;
        double net    = gross - pf;

        System.out.println("========== SALARY SLIP (Tester) ==========");
        System.out.println("Name         : " + getName());
        System.out.println("Testing Type : " + testingType);
        System.out.printf ("Basic Salary : Rs. %8.2f%n", basic);
        System.out.printf ("HRA (18%%)   : Rs. %8.2f%n", hra);
        System.out.printf ("DA  (12%%)   : Rs. %8.2f%n", da);
        System.out.printf ("Skills Allow : Rs. %8.2f%n", skills);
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
        System.out.println("Testing Type : " + testingType);
        System.out.println("Bugs Reported: " + bugsReported);
        System.out.println("Type         : Tester");
        System.out.println("----------------------------------------");
    }
}
