// ============================================================
// File Handling Utility
// Demonstrates: File I/O using BufferedReader / PrintWriter
// ============================================================

import java.io.*;
import java.util.*;

public class FileHandler {

    private static final String DEFAULT_FILE = "employees.csv";

    // ---------- SAVE employees list to CSV file ----------
    public static void saveToFile(List<Employee> employeeList, String fileName) {
        // Use DEFAULT_FILE if no name provided
        if (fileName == null || fileName.isEmpty()) {
            fileName = DEFAULT_FILE;
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            // Write CSV header
            writer.println("EmpID,Name,Email,Department,BasicSalary,Designation,ExtraField1,ExtraField2,Type");

            for (Employee emp : employeeList) {
                if (emp instanceof Developer) {
                    Developer d = (Developer) emp;
                    writer.println(emp.toCSV() + "," + d.getProgrammingLanguage()
                            + "," + d.getExperienceYears() + ",Developer");
                } else if (emp instanceof Manager) {
                    Manager m = (Manager) emp;
                    writer.println(emp.toCSV() + "," + m.getTeamSize()
                            + "," + m.getProjectName() + ",Manager");
                } else if (emp instanceof Tester) {
                    Tester t = (Tester) emp;
                    writer.println(emp.toCSV() + "," + t.getTestingType()
                            + "," + t.getBugsReported() + ",Tester");
                } else {
                    writer.println(emp.toCSV() + ",N/A,N/A,Employee");
                }
            }

            System.out.println("[File] Data saved to: " + fileName);

        } catch (IOException e) {
            System.out.println("[File Error] Could not save file: " + e.getMessage());
        }
    }

    // ---------- LOAD employees from CSV file ----------
    public static List<Employee> loadFromFile(String fileName) {
        List<Employee> list = new ArrayList<>();

        if (fileName == null || fileName.isEmpty()) {
            fileName = DEFAULT_FILE;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) { firstLine = false; continue; } // skip header
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",");

                if (parts.length < 9) {
                    System.out.println("[File Warning] Skipping invalid line: " + line);
                    continue;
                }

                int    empId   = Integer.parseInt(parts[0].trim());
                String name    = parts[1].trim();
                String email   = parts[2].trim();
                String dept    = parts[3].trim();
                double salary  = Double.parseDouble(parts[4].trim());
                // parts[5] = designation (not used separately; set by subclass)
                String extra1  = parts[6].trim();
                String extra2  = parts[7].trim();
                String type    = parts[8].trim();

                switch (type) {
                    case "Developer":
                        list.add(new Developer(empId, name, email, dept, salary,
                                extra1, Integer.parseInt(extra2)));
                        break;
                    case "Manager":
                        list.add(new Manager(empId, name, email, dept, salary,
                                Integer.parseInt(extra1), extra2));
                        break;
                    case "Tester":
                        list.add(new Tester(empId, name, email, dept, salary,
                                extra1, Integer.parseInt(extra2)));
                        break;
                    default:
                        System.out.println("[File] Unknown type skipped: " + type);
                }
            }

            System.out.println("[File] Loaded " + list.size() + " records from: " + fileName);

        } catch (FileNotFoundException e) {
            // Custom exception handling for missing file
            System.out.println("[File Error] File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("[File Error] Error reading file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("[File Error] Bad number format in file: " + e.getMessage());
        }

        return list;
    }
}
