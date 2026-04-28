package org.restassured.config;

/**
 * Centralized configuration class for API automation framework
 */
public class APIConfig {

    // API Configuration
    public static final String BASE_URI = "https://dummy.restapiexample.com";
    public static final String BASE_PATH = "/api/v1";

    // Endpoints
    public static final String ENDPOINT_GET_ALL_EMPLOYEES = "/employees";
    public static final String ENDPOINT_GET_EMPLOYEE_BY_ID = "/employee/{id}";
    public static final String ENDPOINT_CREATE_EMPLOYEE = "/create";
    public static final String ENDPOINT_UPDATE_EMPLOYEE = "/update/{id}";
    public static final String ENDPOINT_DELETE_EMPLOYEE = "/delete/{id}";

    // Request/Response Configuration
    public static final long RESPONSE_TIMEOUT = 10000; // milliseconds
    public static final long MAX_ACCEPTABLE_RESPONSE_TIME = 5000; // milliseconds

    // Test Data Constants
    public static final int VALID_EMPLOYEE_ID = 1;
    public static final int INVALID_EMPLOYEE_ID = 99999;

    // Response Status Codes
    public static final int STATUS_OK = 200;
    public static final int STATUS_CREATED = 201;
    public static final int STATUS_BAD_REQUEST = 400;
    public static final int STATUS_UNAUTHORIZED = 401;
    public static final int STATUS_FORBIDDEN = 403;
    public static final int STATUS_NOT_FOUND = 404;
    public static final int STATUS_INTERNAL_SERVER_ERROR = 500;

    // Response Keys
    public static final String RESPONSE_KEY_STATUS = "status";
    public static final String RESPONSE_KEY_DATA = "data";
    public static final String RESPONSE_KEY_MESSAGE = "message";

    // Content Types
    public static final String CONTENT_TYPE_JSON = "application/json";
    public static final String CONTENT_TYPE_XML = "application/xml";

    // Assertion Messages
    public static final String SUCCESS_STATUS = "success";

    /**
     * Get full API URL
     */
    public static String getFullApiUrl(String endpoint) {
        return BASE_URI + BASE_PATH + endpoint;
    }

    /**
     * Get full endpoint with base path
     */
    public static String getEndpointWithPath(String endpoint) {
        return BASE_PATH + endpoint;
    }
}

