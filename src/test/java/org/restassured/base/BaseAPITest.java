package org.restassured.base;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.restassured.client.APIClient;

/**
 * Base Test Class for API tests
 * Provides common setup and teardown for all test classes
 */
public class BaseAPITest {

    protected APIClient apiClient;

    @BeforeClass
    public void setUp() {
        System.out.println("========== Test Setup ==========");
        apiClient = new APIClient();
        System.out.println("API Client initialized");
    }

    @AfterClass
    public void tearDown() {
        System.out.println("========== Test Teardown ==========");
        apiClient = null;
        System.out.println("Test completed and cleaned up");
    }

    /**
     * Log test information
     */
    protected void logTestInfo(String testName, String description) {
        System.out.println("\n========== " + testName + " ==========");
        System.out.println("Description: " + description);
    }
}

