// ============================================================
// Multithreading Classes
// Demonstrates: Multithreading (Thread, Runnable)
// ============================================================

import java.util.List;

// -------------------------------------------------------
// Thread 1: AutoSave — saves data to file every 60 seconds
// -------------------------------------------------------
class AutoSaveThread extends Thread {

    private List<Employee> employeeList;
    private volatile boolean running = true;  // volatile for thread safety

    public AutoSaveThread(List<Employee> employeeList) {
        this.employeeList = employeeList;
        setDaemon(true);  // Daemon thread: stops when main program stops
        setName("AutoSave-Thread");
    }

    // Signal thread to stop
    public void stopThread() {
        running = false;
    }

    @Override
    public void run() {
        while (running) {
            try {
                // Wait 60 seconds between autosaves
                Thread.sleep(60000);
                if (running) {
                    FileHandler.saveToFile(employeeList, "employees_autosave.csv");
                    System.out.println("\n[AutoSave] Data saved automatically at "
                            + new java.util.Date());
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}

// -------------------------------------------------------
// Thread 2: LoadingAnimation — shows a spinner in console
// Used when processing salary or loading data
// -------------------------------------------------------
class LoadingAnimationThread extends Thread {

    private String message;
    private volatile boolean running = true;

    public LoadingAnimationThread(String message) {
        this.message = message;
        setDaemon(true);
    }

    public void stopAnimation() {
        running = false;
    }

    @Override
    public void run() {
        // Spinner frames
        String[] spinner = {"|", "/", "-", "\\"};
        int i = 0;
        while (running) {
            try {
                // \r returns cursor to start of line (overwrites)
                System.out.print("\r" + spinner[i % 4] + " " + message + "...");
                i++;
                Thread.sleep(150);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.print("\r" + message + "... Done!       \n");
    }
}

// -------------------------------------------------------
// Thread 3: SalaryProcessing — simulates batch salary calc
// -------------------------------------------------------
class SalaryProcessingThread extends Thread {

    private List<Employee> employeeList;

    public SalaryProcessingThread(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }

    @Override
    public void run() {
        System.out.println("\n[Salary Thread] Processing salaries for all employees...");
        double totalPayout = 0;

        for (Employee emp : employeeList) {
            if (emp instanceof Payable) {
                Payable p = (Payable) emp;
                double salary = p.calculateSalary();
                totalPayout += salary;

                try { Thread.sleep(100); }  // Simulate processing delay
                catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
        }

        System.out.printf("[Salary Thread] Total monthly payout: Rs. %.2f%n", totalPayout);
        System.out.println("[Salary Thread] Processing complete.");
    }
}
