// ============================================================
// Custom Exception Classes
// Demonstrates: Exception Handling (custom exceptions)
// ============================================================

// Exception for invalid employee ID
class InvalidEmployeeIdException extends Exception {
    public InvalidEmployeeIdException(String message) {
        super(message);
    }
}

// Exception for invalid salary value
class InvalidSalaryException extends Exception {
    public InvalidSalaryException(String message) {
        super(message);
    }
}

// Exception when employee is not found
class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}
