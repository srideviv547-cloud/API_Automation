package org.restassured.tests;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.restassured.base.BaseAPITest;
import org.restassured.utils.AssertionUtils;
import org.restassured.models.Employee;

/**
 * Test class for demonstrating REST Assured API Automation Framework
 * Contains separate test methods for each API operation
 */
public class MainTest extends BaseAPITest {

    @Test(description = "Test get all employees")
    public void testGetAllEmployees() {
        logTestInfo("GET All Employees", "Verify that all employees can be retrieved");

        Response response = apiClient.getAllEmployees();

        // Assert status code - fail if not 200
        AssertionUtils.assertStatusCode(response, 200);
        System.out.println("✓ Status code assertion passed: " + response.getStatusCode());

        // Validate content type
        AssertionUtils.assertContentType(response, "json");
        System.out.println("✓ Content type is JSON");

        try {
            // Additional assertions for response content
            AssertionUtils.assertResponseBodyNotEmpty(response);
            AssertionUtils.assertResponseSuccess(response);
            AssertionUtils.assertResponseContainsKey(response, "data");
            System.out.println("✓ Successfully retrieved all employees");
        } catch (Exception e) {
            System.out.println("⚠ Response validation failed: " + e.getMessage());
            AssertionUtils.printResponseDetails(response);
            throw new AssertionError("Response validation failed: " + e.getMessage());
        }
    }

    @Test(description = "Test get employee by ID")
    public void testGetEmployeeById() {
        logTestInfo("GET Employee By ID", "Verify that a specific employee can be retrieved by ID");

        int employeeId = 1;
        Response response = apiClient.getEmployeeById(employeeId);

        System.out.println("Response Status: " + response.getStatusCode());
        System.out.println("Response Content-Type: " + response.getContentType());

        // Assert status code - fail if not 200
        AssertionUtils.assertStatusCode(response, 200);
        System.out.println("✓ Status code assertion passed: " + response.getStatusCode());

        // Assert content type
        AssertionUtils.assertContentType(response, "json");
        System.out.println("✓ Content type is JSON");

        try {
            // Additional assertions for response content
            AssertionUtils.assertResponseSuccess(response);
            AssertionUtils.assertResponseContainsKey(response, "data");
            AssertionUtils.assertResponseValue(response, "data.id", employeeId);

            String employeeName = response.jsonPath().getString("data.employee_name");
            System.out.println("✓ Employee retrieved: " + employeeName);
        } catch (Exception e) {
            System.out.println("⚠ Response validation failed: " + e.getMessage());
            System.out.println("Response body: " + response.getBody().asString());
            throw new AssertionError("Response validation failed: " + e.getMessage());
        }
    }

    @Test(description = "Test create new employee")
    public void testCreateEmployee() {
        logTestInfo("POST Create Employee", "Verify that a new employee can be created");

        Employee newEmployee = new Employee("Framework Test", 75000, 28);
        Response response = apiClient.createEmployee(newEmployee);

        // Assert status code - fail if not 200
        AssertionUtils.assertStatusCode(response, 200);
        System.out.println("✓ Status code assertion passed: " + response.getStatusCode());

        // Assert content type
        AssertionUtils.assertContentType(response, "json");
        System.out.println("✓ Content type is JSON");

        try {
            // Additional assertions for response content
            AssertionUtils.assertResponseSuccess(response);
            AssertionUtils.assertResponseContainsKey(response, "data");

            String newEmployeeId = response.jsonPath().getString("data.id");
            System.out.println("✓ Employee created with ID: " + newEmployeeId);
        } catch (Exception e) {
            System.out.println("⚠ Response validation failed: " + e.getMessage());
            throw new AssertionError("Response validation failed: " + e.getMessage());
        }
    }

    @Test(description = "Test update employee")
    public void testUpdateEmployee() {
        logTestInfo("PUT Update Employee", "Verify that an employee can be updated");

        Employee updatedEmployee = new Employee("Updated Framework Test", 85000, 29);
        Response response = apiClient.updateEmployee(21, updatedEmployee);

        // Assert status code - fail if not 200
        AssertionUtils.assertStatusCode(response, 200);
        System.out.println("✓ Status code assertion passed: " + response.getStatusCode());

        // Assert content type
        AssertionUtils.assertContentType(response, "json");
        System.out.println("✓ Content type is JSON");

        // Additional validations
        AssertionUtils.assertResponseBodyNotEmpty(response);
        System.out.println("✓ Employee update request completed successfully");
    }

    @Test(description = "Test delete employee")
    public void testDeleteEmployee() {
        logTestInfo("DELETE Employee", "Verify that an employee can be deleted");

        Response response = apiClient.deleteEmployee(2);

        // Assert status code - fail if not 200
        AssertionUtils.assertStatusCode(response, 200);
        System.out.println("✓ Status code assertion passed: " + response.getStatusCode());

        // Assert content type
        AssertionUtils.assertContentType(response, "json");
        System.out.println("✓ Content type is JSON");

        // Additional validations
        AssertionUtils.assertResponseBodyNotEmpty(response);
        System.out.println("✓ Employee delete request completed successfully");
    }

}