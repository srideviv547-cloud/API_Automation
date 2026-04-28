package org.restassured.utils;

import org.restassured.models.Employee;

/**
 * Test data and fixtures for API testing
 */
public class TestDataFactory {

    /**
     * Create a sample employee with default values
     */
    public static Employee createDefaultEmployee() {
        return new Employee("Default Employee", 50000, 30);
    }

    /**
     * Create an employee with specific details
     */
    public static Employee createEmployee(String name, int salary, int age) {
        return new Employee(name, salary, age);
    }

    /**
     * Create a valid employee for testing
     */
    public static Employee createValidEmployee() {
        return new Employee("Valid Test Employee", 55000, 28);
    }

    /**
     * Create an employee with high salary
     */
    public static Employee createHighSalaryEmployee() {
        return new Employee("High Salary Employee", 500000, 45);
    }

    /**
     * Create an employee with low salary
     */
    public static Employee createLowSalaryEmployee() {
        return new Employee("Low Salary Employee", 20000, 22);
    }

    /**
     * Create an employee with minimum age
     */
    public static Employee createMinAgeEmployee() {
        return new Employee("Young Employee", 30000, 18);
    }

    /**
     * Create an employee with maximum age
     */
    public static Employee createMaxAgeEmployee() {
        return new Employee("Senior Employee", 80000, 65);
    }

    /**
     * Create an employee with special characters in name
     */
    public static Employee createEmployeeWithSpecialChars() {
        return new Employee("Employee@#$%^&*()", 45000, 35);
    }

    /**
     * Create an employee with very long name
     */
    public static Employee createEmployeeWithLongName() {
        String longName = "A".repeat(100) + " Employee";
        return new Employee(longName, 50000, 30);
    }

    /**
     * Create an employee with minimum salary
     */
    public static Employee createMinSalaryEmployee() {
        return new Employee("Minimum Salary", 0, 25);
    }

    /**
     * Create an employee with maximum salary
     */
    public static Employee createMaxSalaryEmployee() {
        return new Employee("Maximum Salary", Integer.MAX_VALUE, 50);
    }

    /**
     * Test data for parameterized tests
     */
    public static Object[][] getEmployeeTestData() {
        return new Object[][] {
                {"John Doe", 50000, 28},
                {"Jane Smith", 60000, 32},
                {"Bob Johnson", 55000, 30},
                {"Alice Williams", 70000, 35},
                {"Charlie Brown", 45000, 25},
        };
    }

    /**
     * Test data with edge cases
     */
    public static Object[][] getEmployeeEdgeCaseData() {
        return new Object[][] {
                {"", 50000, 30},  // Empty name
                {"A", 0, 18},     // Minimum values
                {"X".repeat(255), Integer.MAX_VALUE, 99},  // Maximum values
                {"Test-Employee", 50000, 30},  // Special chars
                {"  Spaces  ", 50000, 30},     // Extra spaces
        };
    }
}

