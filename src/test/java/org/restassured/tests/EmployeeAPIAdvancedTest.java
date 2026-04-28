package org.restassured.tests;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.restassured.base.BaseAPITest;
import org.restassured.utils.AssertionUtils;
import org.restassured.models.Employee;

/**
 * Advanced test class with data-driven tests and edge cases
 */
public class EmployeeAPIAdvancedTest extends BaseAPITest {

    @Test(description = "Test response content type header")
    public void testResponseContentTypeHeader() {
        logTestInfo("Content Type Validation", "Verify response has correct content type header");

        Response response = apiClient.getAllEmployees();

        AssertionUtils.assertStatusCode(response, 200);
        AssertionUtils.assertContentType(response, "application/json");
        AssertionUtils.assertResponseHeaderExists(response, "Content-Type");

        System.out.println("✓ Content type header validated: " + response.getContentType());
    }
//expected failure validation
    @Test(description = "Test get employee response structure")
    public void testGetEmployeeResponseStructure() {
        logTestInfo("Response Structure Validation", "Verify response has required fields");

        Response response = apiClient.getEmployeeById(1);

        AssertionUtils.assertStatusCode(response, 200);
        AssertionUtils.assertResponseContainsKey(response, "status");
        AssertionUtils.assertResponseContainsKey(response, "data");
        AssertionUtils.assertResponseContainsKey(response, "message");

        // Verify data structure
        AssertionUtils.assertResponseContainsText(response, "id");
        System.out.println("✓ Response structure is valid");
    }

    @DataProvider(name = "employeeTestData")
    public Object[][] employeeTestData() {
        return new Object[][] {
                {"Alice Smith", 55000, 28},
                {"Bob Johnson", 65000, 35},
                {"Charlie Brown", 75000, 42},
        };
    }




    @Test(description = "Test employee age validation")
    public void testEmployeeAgeValidation() {
        logTestInfo("Age Validation Test", "Verify employee age constraints");

        Employee employee = new Employee("Test Employee", 50000, 0);
        Response response = apiClient.createEmployee(employee);

        AssertionUtils.assertStatusCode(response, 200);
        System.out.println("✓ Employee age validation passed");
    }



    @Test(description = "Test API response body is JSON format")
    public void testResponseBodyIsJSON() {
        logTestInfo("JSON Format Validation", "Verify response is valid JSON");

        Response response = apiClient.getAllEmployees();
        AssertionUtils.assertStatusCode(response, 200);

        try {
            response.jsonPath().getMap("");
            System.out.println("✓ Response is valid JSON format");
        } catch (Exception e) {
            throw new AssertionError("Response is not valid JSON: " + e.getMessage());
        }
    }
}

