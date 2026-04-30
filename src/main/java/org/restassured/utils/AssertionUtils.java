package org.restassured.utils;

import io.restassured.response.Response;
import io.restassured.path.json.JsonPath;

/**
 * Utility class for API Response validation and assertions
 */
public class AssertionUtils {

    /**
     * Assert response status code
     */
    public static void assertStatusCode(Response response, int expectedStatusCode) {
        int actualStatus = response.getStatusCode();
        if (actualStatus == 429) {
            throw new AssertionError("API Rate Limit Exceeded (429). Please wait before retrying.");
        }
        assert actualStatus == expectedStatusCode :
                "Expected status code: " + expectedStatusCode + " but got: " + actualStatus;
    }

    /**
     * Assert response status code is successful (2xx)
     */
    public static void assertStatusCodeSuccess(Response response) {
        int status = response.getStatusCode();
        if (status == 429) {
            throw new AssertionError("API Rate Limit Exceeded (429). Please wait before retrying.");
        }
        assert status >= 200 && status < 300 :
                "Expected successful status code (2xx) but got: " + status;


    assert status >= 200 && status < 401 :
            "Expected successful status code (2xx) but got: " + status;
}

    /**
     * Check if response has rate limiting error (429)
     */
    public static boolean isRateLimited(Response response) {
        return response.getStatusCode() == 429;
    }

    /**
     * Assert response is NOT rate limited
     */
    public static void assertNotRateLimited(Response response) {
        assert response.getStatusCode() != 429 :
                "API Rate Limit Exceeded (429). Current status: " + response.getStatusCode();
    }

    /**
     * Assert response contains a specific message
     */
    public static void assertResponseMessage(Response response, String expectedMessage) {
        String actualMessage = response.jsonPath().getString("message");
        assert actualMessage.equals(expectedMessage) :
                "Expected message: " + expectedMessage + " but got: " + actualMessage;
    }

    /**
     * Assert response status is success
     */
    public static void assertResponseSuccess(Response response) {
        String status = response.jsonPath().getString("status");
        assert "success".equalsIgnoreCase(status) :
                "Expected status 'success' but got: " + status;
    }

    /**
     * Assert response body is not null or empty
     */
    public static void assertResponseBodyNotEmpty(Response response) {
        String body = response.getBody().asString();
        assert body != null && !body.isEmpty() :
                "Response body is null or empty";
    }

    /**
     * Assert response contains a specific key
     */
    public static void assertResponseContainsKey(Response response, String key) {
        JsonPath jsonPath = response.jsonPath();
        Object value = jsonPath.get(key);
        assert value != null :
                "Response does not contain key: " + key;
    }

    /**
     * Assert response value equals expected value
     */
    public static void assertResponseValue(Response response, String jsonPath, Object expectedValue) {
        Object actualValue = response.jsonPath().get(jsonPath);
        assert actualValue.equals(expectedValue) :
                "Expected value: " + expectedValue + " at path: " + jsonPath +
                " but got: " + actualValue;
    }

    /**
     * Assert response contains a specific text
     */
    public static void assertResponseContainsText(Response response, String expectedText) {
        String body = response.getBody().asString();
        assert body.contains(expectedText) :
                "Response body does not contain: " + expectedText;
    }

    /**
     * Assert response content type
     */
    public static void assertContentType(Response response, String expectedContentType) {
        String actualContentType = response.getContentType();
        assert actualContentType.contains(expectedContentType) :
                "Expected content type: " + expectedContentType + " but got: " + actualContentType;
    }

    /**
     * Assert response header exists
     */
    public static void assertResponseHeaderExists(Response response, String headerName) {
        String headerValue = response.getHeader(headerName);
        assert headerValue != null :
                "Response header '" + headerName + "' does not exist";
    }

    /**
     * Assert response header value
     */
    public static void assertResponseHeaderValue(Response response, String headerName, String expectedValue) {
        String actualValue = response.getHeader(headerName);
        assert actualValue.equals(expectedValue) :
                "Expected header value: " + expectedValue + " but got: " + actualValue;
    }

    /**
     * Assert response time is within expected range (milliseconds)
     */
    public static void assertResponseTime(Response response, long maxTimeInMillis) {
        long actualTime = response.getTime();
        assert actualTime <= maxTimeInMillis :
                "Expected response time <= " + maxTimeInMillis + "ms but got: " + actualTime + "ms";
    }

    /**
     * Print response details for debugging
     */
    public static void printResponseDetails(Response response) {
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Content Type: " + response.getContentType());
        System.out.println("Response Time: " + response.getTime() + "ms");
        System.out.println("Response Body:\n" + response.getBody().prettyPrint());
    }
}

