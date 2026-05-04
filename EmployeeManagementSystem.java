// ============================================================
// Main Class: EmployeeManagementSystem
// Entry point — runs the menu-driven console application
// ============================================================

import java.util.*;

public class EmployeeManagementSystem {

    // In-memory list of all employees
    static List<Employee> employeeList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        printBanner();

        // Start background AutoSave thread
        AutoSaveThread autoSave = new AutoSaveThread(employeeList);
        autoSave.start();
        System.out.println("[System] AutoSave thread started (saves every 60 seconds)");

        // Load existing data on startup if file exists
        List<Employee> loaded = FileHandler.loadFromFile("employees.csv");
        if (!loaded.isEmpty()) {
            employeeList.addAll(loaded);
        }

        // ---- Main menu loop ----
        boolean running = true;
        while (running) {
            printMenu();
            int choice = getMenuChoice();

            switch (choice) {
                case 1:  addEmployee();              break;
                case 2:  viewAllEmployees();         break;
                case 3:  searchEmployeeById();       break;
                case 4:  updateEmployee();           break;
                case 5:  deleteEmployee();           break;
                case 6:  calculateSalary();          break;
                case 7:  displayByDepartment();      break;
                case 8:  saveToFile();               break;
                case 9:  loadFromFile();             break;
                case 10: dbOperationsMenu();         break;
                case 11: processSalaryWithThread();  break;
                case 0:
                    // Save on exit
                    FileHandler.saveToFile(employeeList, "employees.csv");
                    autoSave.stopThread();
                    System.out.println("\nThank you! Goodbye.");
                    running = false;
                    break;
                default:
                    System.out.println("[Error] Invalid choice. Please try again.");
            }
        }
    }

    // ============================================================
    // 1. ADD EMPLOYEE
    // ============================================================
    static void addEmployee() {
        System.out.println("\n===== ADD EMPLOYEE =====");
        System.out.println("Select type: 1=Developer  2=Manager  3=Tester");
        int type = getMenuChoice();

        try {
            System.out.print("Enter Employee ID   : ");
            int id = Integer.parseInt(sc.nextLine().trim());

            // Validate ID is positive
            if (id <= 0) throw new InvalidEmployeeIdException("Employee ID must be a positive number.");

            // Check for duplicate ID
            for (Employee e : employeeList) {
                if (e.getEmpId() == id) {
                    throw new InvalidEmployeeIdException("Employee with ID " + id + " already exists!");
                }
            }

            System.out.print("Enter Name          : ");
            String name = sc.nextLine().trim();

            System.out.print("Enter Email         : ");
            String email = sc.nextLine().trim();

            System.out.print("Enter Department    : ");
            String dept = sc.nextLine().trim();

            System.out.print("Enter Basic Salary  : ");
            double salary = Double.parseDouble(sc.nextLine().trim());

            // Validate salary
            if (salary <= 0) throw new InvalidSalaryException("Salary must be greater than 0.");

            Employee emp = null;

            if (type == 1) {
                // Developer
                System.out.print("Programming Language: ");
                String lang = sc.nextLine().trim();
                System.out.print("Experience (years)  : ");
                int exp = Integer.parseInt(sc.nextLine().trim());
                emp = new Developer(id, name, email, dept, salary, lang, exp);

            } else if (type == 2) {
                // Manager
                System.out.print("Team Size           : ");
                int teamSize = Integer.parseInt(sc.nextLine().trim());
                System.out.print("Project Name        : ");
                String project = sc.nextLine().trim();
                emp = new Manager(id, name, email, dept, salary, teamSize, project);

            } else if (type == 3) {
                // Tester
                System.out.print("Testing Type (Manual/Automation/Performance): ");
                String testType = sc.nextLine().trim();
                System.out.print("Bugs Reported       : ");
                int bugs = Integer.parseInt(sc.nextLine().trim());
                emp = new Tester(id, name, email, dept, salary, testType, bugs);

            } else {
                System.out.println("Invalid type selected.");
                return;
            }

            employeeList.add(emp);
            System.out.println("[Success] Employee added: " + emp.getName());

        } catch (InvalidEmployeeIdException | InvalidSalaryException e) {
            System.out.println("[Validation Error] " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("[Input Error] Please enter valid numeric values.");
        }
    }

    // ============================================================
    // 2. VIEW ALL EMPLOYEES
    // ============================================================
    static void viewAllEmployees() {
        System.out.println("\n===== ALL EMPLOYEES =====");
        if (employeeList.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        // Show loading animation while "fetching"
        LoadingAnimationThread loader = new LoadingAnimationThread("Loading employees");
        loader.start();
        try { Thread.sleep(800); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        loader.stopAnimation();
        try { Thread.sleep(200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }

        System.out.printf("%-6s %-18s %-12s %-12s %-12s %s%n",
                "ID", "Name", "Designation", "Department", "Salary", "Type");
        System.out.println("--------------------------------------------------------------------------");

        for (Employee emp : employeeList) {
            String type = emp.getClass().getSimpleName();
            System.out.printf("%-6d %-18s %-12s %-12s Rs.%-10.2f %s%n",
                    emp.getEmpId(), emp.getName(), emp.getDesignation(),
                    emp.getDepartment(), emp.getBasicSalary(), type);
        }
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Total: " + employeeList.size() + " employee(s)");
    }

    // ============================================================
    // 3. SEARCH EMPLOYEE BY ID
    // ============================================================
    static void searchEmployeeById() {
        System.out.println("\n===== SEARCH EMPLOYEE =====");
        try {
            System.out.print("Enter Employee ID to search: ");
            int id = Integer.parseInt(sc.nextLine().trim());

            if (id <= 0) throw new InvalidEmployeeIdException("ID must be positive.");

            Employee found = findById(id);  // throws EmployeeNotFoundException
            found.displayInfo();            // Polymorphism — calls subclass method

        } catch (InvalidEmployeeIdException e) {
            System.out.println("[Error] " + e.getMessage());
        } catch (EmployeeNotFoundException e) {
            System.out.println("[Not Found] " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("[Input Error] Please enter a valid integer ID.");
        }
    }

    // ============================================================
    // 4. UPDATE EMPLOYEE
    // ============================================================
    static void updateEmployee() {
        System.out.println("\n===== UPDATE EMPLOYEE =====");
        try {
            System.out.print("Enter Employee ID to update: ");
            int id = Integer.parseInt(sc.nextLine().trim());

            Employee emp = findById(id);

            System.out.println("Current details:");
            emp.displayInfo();

            System.out.println("What to update? 1=Name  2=Email  3=Department  4=Salary");
            int choice = getMenuChoice();

            switch (choice) {
                case 1:
                    System.out.print("New Name: ");
                    emp.setName(sc.nextLine().trim());
                    break;
                case 2:
                    System.out.print("New Email: ");
                    emp.setEmail(sc.nextLine().trim());
                    break;
                case 3:
                    System.out.print("New Department: ");
                    emp.setDepartment(sc.nextLine().trim());
                    break;
                case 4:
                    System.out.print("New Basic Salary: ");
                    double newSalary = Double.parseDouble(sc.nextLine().trim());
                    if (newSalary <= 0) throw new InvalidSalaryException("Salary must be > 0");
                    emp.setBasicSalary(newSalary);
                    break;
                default:
                    System.out.println("Invalid option.");
                    return;
            }
            System.out.println("[Success] Employee updated.");

        } catch (EmployeeNotFoundException e) {
            System.out.println("[Not Found] " + e.getMessage());
        } catch (InvalidSalaryException e) {
            System.out.println("[Error] " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("[Input Error] Invalid number.");
        }
    }

    // ============================================================
    // 5. DELETE EMPLOYEE
    // ============================================================
    static void deleteEmployee() {
        System.out.println("\n===== DELETE EMPLOYEE =====");
        try {
            System.out.print("Enter Employee ID to delete: ");
            int id = Integer.parseInt(sc.nextLine().trim());

            Employee emp = findById(id);
            System.out.println("Found: " + emp.getName());
            System.out.print("Confirm delete? (yes/no): ");
            String confirm = sc.nextLine().trim();

            if (confirm.equalsIgnoreCase("yes")) {
                employeeList.remove(emp);
                System.out.println("[Success] Employee deleted: " + emp.getName());
            } else {
                System.out.println("Delete cancelled.");
            }

        } catch (EmployeeNotFoundException e) {
            System.out.println("[Not Found] " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("[Input Error] Invalid ID.");
        }
    }

    // ============================================================
    // 6. CALCULATE SALARY
    // ============================================================
    static void calculateSalary() {
        System.out.println("\n===== CALCULATE SALARY =====");
        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine().trim());

            Employee emp = findById(id);

            if (emp instanceof Payable) {
                Payable p = (Payable) emp;  // Polymorphism via interface

                System.out.print("Enter performance rating (1-5): ");
                int rating = Integer.parseInt(sc.nextLine().trim());

                if (rating < 1 || rating > 5) {
                    System.out.println("[Error] Rating must be between 1 and 5.");
                    return;
                }

                p.displaySalarySlip();
                double bonus = p.calculateBonus(rating);
                System.out.printf("Performance Bonus (Rating %d): Rs. %.2f%n", rating, bonus);

            } else {
                System.out.println("[Info] This employee type doesn't have payroll calculated.");
            }

        } catch (EmployeeNotFoundException e) {
            System.out.println("[Not Found] " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("[Input Error] Invalid input.");
        }
    }

    // ============================================================
    // 7. DISPLAY BY DEPARTMENT
    // ============================================================
    static void displayByDepartment() {
        System.out.println("\n===== DEPARTMENT-WISE EMPLOYEES =====");
        if (employeeList.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        // Collect all unique departments
        Set<String> departments = new LinkedHashSet<>();
        for (Employee emp : employeeList) {
            departments.add(emp.getDepartment());
        }

        for (String dept : departments) {
            System.out.println("\n----- Department: " + dept + " -----");
            for (Employee emp : employeeList) {
                if (emp.getDepartment().equalsIgnoreCase(dept)) {
                    System.out.println("  [" + emp.getEmpId() + "] " + emp.getName()
                            + " - " + emp.getDesignation());
                }
            }
        }
    }

    // ============================================================
    // 8. SAVE TO FILE
    // ============================================================
    static void saveToFile() {
        System.out.print("Enter filename (leave blank for 'employees.csv'): ");
        String name = sc.nextLine().trim();
        FileHandler.saveToFile(employeeList, name.isEmpty() ? "employees.csv" : name);
    }

    // ============================================================
    // 9. LOAD FROM FILE
    // ============================================================
    static void loadFromFile() {
        System.out.print("Enter filename to load (leave blank for 'employees.csv'): ");
        String name = sc.nextLine().trim();
        List<Employee> loaded = FileHandler.loadFromFile(name.isEmpty() ? "employees.csv" : name);
        if (!loaded.isEmpty()) {
            employeeList.clear();
            employeeList.addAll(loaded);
            System.out.println("Loaded " + loaded.size() + " employees into memory.");
        }
    }

    // ============================================================
    // 10. DATABASE OPERATIONS MENU
    // ============================================================
    static void dbOperationsMenu() {
        System.out.println("\n===== DATABASE OPERATIONS =====");
        System.out.println("1. Test DB Connection");
        System.out.println("2. Save all employees to DB");
        System.out.println("3. Fetch all from DB");
        System.out.println("4. Search employee in DB by ID");
        System.out.println("5. Delete employee from DB by ID");
        System.out.println("0. Back to main menu");
        int choice = getMenuChoice();

        switch (choice) {
            case 1:
                DatabaseHandler.testConnection();
                break;
            case 2:
                for (Employee emp : employeeList) {
                    DatabaseHandler.insertEmployee(emp);
                }
                break;
            case 3:
                DatabaseHandler.fetchAllEmployees();
                break;
            case 4:
                System.out.print("Enter Employee ID: ");
                try {
                    int id = Integer.parseInt(sc.nextLine().trim());
                    DatabaseHandler.fetchEmployeeById(id);
                } catch (NumberFormatException e) {
                    System.out.println("[Error] Invalid ID.");
                }
                break;
            case 5:
                System.out.print("Enter Employee ID to delete from DB: ");
                try {
                    int id = Integer.parseInt(sc.nextLine().trim());
                    DatabaseHandler.deleteEmployeeFromDB(id);
                } catch (NumberFormatException e) {
                    System.out.println("[Error] Invalid ID.");
                }
                break;
            case 0:
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    // ============================================================
    // 11. PROCESS SALARY WITH THREAD (bonus feature)
    // ============================================================
    static void processSalaryWithThread() {
        System.out.println("\n===== SALARY PROCESSING (Multithreaded) =====");
        if (employeeList.isEmpty()) {
            System.out.println("No employees to process.");
            return;
        }
        SalaryProcessingThread salThread = new SalaryProcessingThread(employeeList);
        salThread.start();
        try { salThread.join(); }  // Wait for thread to finish
        catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    // ============================================================
    // Helper: Find employee by ID (throws exception if not found)
    // ============================================================
    static Employee findById(int id) throws EmployeeNotFoundException {
        for (Employee emp : employeeList) {
            if (emp.getEmpId() == id) return emp;
        }
        throw new EmployeeNotFoundException("No employee found with ID: " + id);
    }

    // ============================================================
    // Helper: Read menu choice safely
    // ============================================================
    static int getMenuChoice() {
        try {
            System.out.print("Enter choice: ");
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[Input Error] Please enter a number.");
            return -1;
        }
    }

    // ============================================================
    // Helper: Print banner
    // ============================================================
    static void printBanner() {
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║     EMPLOYEE MANAGEMENT SYSTEM - IT SECTOR          ║");
        System.out.println("║          Console-based Java Application              ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println();
    }

    // ============================================================
    // Helper: Print main menu
    // ============================================================
    static void printMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println(" 1. Add Employee");
        System.out.println(" 2. View All Employees");
        System.out.println(" 3. Search Employee by ID");
        System.out.println(" 4. Update Employee Details");
        System.out.println(" 5. Delete Employee");
        System.out.println(" 6. Calculate Salary / Salary Slip");
        System.out.println(" 7. Department-wise Employee Display");
        System.out.println(" 8. Save Data to File");
        System.out.println(" 9. Load Data from File");
        System.out.println("10. Database Operations (JDBC)");
        System.out.println("11. Process All Salaries (Thread)");
        System.out.println(" 0. Exit");
        System.out.println("================================");
    }
}
