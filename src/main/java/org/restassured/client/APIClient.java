package org.restassured.client;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.restassured.config.APIRequestBuilder;
import org.restassured.models.Employee;

/**
 * API Client for Dummy REST API
 * Base URL: <a href="https://dummy.restapiexample.com/">https://dummy.restapiexample.com/</a>
 */
public class APIClient {

    private static final String BASE_URI = "https://dummy.restapiexample.com";
    private static final String BASE_PATH = "/api/v1";

    /**
     * GET all employees
     */
    public Response getAllEmployees() {
        RequestSpecification request = new APIRequestBuilder()
                .baseUri(BASE_URI)
                .basePath(BASE_PATH)
                .contentType(ContentType.JSON)
                .build();

        return request.get("/employees");
    }

    /**
     * GET employee by ID
     */
    public Response getEmployeeById(int employeeId) {
        RequestSpecification request = new APIRequestBuilder()
                .baseUri(BASE_URI)
                .basePath(BASE_PATH)
                .contentType(ContentType.JSON)
                .pathParam("id", employeeId)
                .build();

        Response response = request.get("/employee/{id}");

        // Check if response is actually JSON
        if (response.getContentType() != null && response.getContentType().contains("json")) {
            return response;
        } else {
            // If not JSON, try alternative endpoint or handle error
            System.out.println("Warning: Response is not JSON. Content-Type: " + response.getContentType());
            System.out.println("Response body: " + response.getBody().asString().substring(0, Math.min(200, response.getBody().asString().length())));
            return response;
        }
    }

    /**
     * POST create new employee
     */
    public Response createEmployee(Employee employee) {
        RequestSpecification request = new APIRequestBuilder()
                .baseUri(BASE_URI)
                .basePath(BASE_PATH)
                .contentType(ContentType.JSON)
                .body(employee)
                .build();

        return request.post("/create");
    }

    /**
     * PUT update employee by ID
     */
    public Response updateEmployee(int employeeId, Employee employee) {
        RequestSpecification request = new APIRequestBuilder()
                .baseUri(BASE_URI)
                .basePath(BASE_PATH)
                .contentType(ContentType.JSON)
                .pathParam("id", employeeId)
                .body(employee)
                .build();

        return request.put("/update/{id}");
    }

    /**
     * DELETE employee by ID
     */
    public Response deleteEmployee(int employeeId) {
        RequestSpecification request = new APIRequestBuilder()
                .baseUri(BASE_URI)
                .basePath(BASE_PATH)
                .contentType(ContentType.JSON)
                .pathParam("id", employeeId)
                .build();

        return request.delete("/delete/{id}");
    }

    /**
     * Generic GET request
     */
    public Response get(String endpoint, Object... params) {
        APIRequestBuilder builder = new APIRequestBuilder()
                .baseUri(BASE_URI)
                .basePath(BASE_PATH)
                .contentType(ContentType.JSON);

        for (int i = 0; i < params.length; i += 2) {
            if (i + 1 < params.length) {
                builder.pathParam(params[i].toString(), params[i + 1]);
            }
        }

        return builder.build().get(endpoint);
    }

    /**
     * Generic POST request
     */
    public Response post(String endpoint, Object body) {
        RequestSpecification request = new APIRequestBuilder()
                .baseUri(BASE_URI)
                .basePath(BASE_PATH)
                .contentType(ContentType.JSON)
                .body(body)
                .build();

        return request.post(endpoint);
    }

    /**
     * Generic PUT request
     */
    public Response put(String endpoint, Object body, Object... params) {
        APIRequestBuilder builder = new APIRequestBuilder()
                .baseUri(BASE_URI)
                .basePath(BASE_PATH)
                .contentType(ContentType.JSON)
                .body(body);

        for (int i = 0; i < params.length; i += 2) {
            if (i + 1 < params.length) {
                builder.pathParam(params[i].toString(), params[i + 1]);
            }
        }

        return builder.build().put(endpoint);
    }

    /**
     * Generic DELETE request
     */
    public Response delete(String endpoint, Object... params) {
        APIRequestBuilder builder = new APIRequestBuilder()
                .baseUri(BASE_URI)
                .basePath(BASE_PATH)
                .contentType(ContentType.JSON);

        for (int i = 0; i < params.length; i += 2) {
            if (i + 1 < params.length) {
                builder.pathParam(params[i].toString(), params[i + 1]);
            }
        }

        return builder.build().delete(endpoint);
    }
}
