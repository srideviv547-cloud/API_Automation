package org.restassured.config;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

/**
 * API Request Builder using Builder Pattern for reusable request configuration
 */
public class APIRequestBuilder {

    private RequestSpecification request;

    public APIRequestBuilder() {
        this.request = RestAssured.given();
    }

    /**
     * Set base URI for the API
     */
    public APIRequestBuilder baseUri(String baseUri) {
        request.baseUri(baseUri);
        return this;
    }

    /**
     * Set base path for the API
     */
    public APIRequestBuilder basePath(String basePath) {
        request.basePath(basePath);
        return this;
    }

    /**
     * Set content type
     */
    public APIRequestBuilder contentType(ContentType contentType) {
        request.contentType(contentType);
        return this;
    }

    /**
     * Add header to the request
     */
    public APIRequestBuilder addHeader(String headerName, String headerValue) {
        request.header(headerName, headerValue);
        return this;
    }

    /**
     * Add multiple headers
     */
    public APIRequestBuilder addHeaders(String... headers) {
        for (int i = 0; i < headers.length; i += 2) {
            if (i + 1 < headers.length) {
                request.header(headers[i], headers[i + 1]);
            }
        }
        return this;
    }

    /**
     * Add query parameter
     */
    public APIRequestBuilder queryParam(String paramName, Object paramValue) {
        request.queryParam(paramName, paramValue);
        return this;
    }

    /**
     * Add path parameter
     */
    public APIRequestBuilder pathParam(String paramName, Object paramValue) {
        request.pathParam(paramName, paramValue);
        return this;
    }

    /**
     * Add body to request
     */
    public APIRequestBuilder body(Object body) {
        request.body(body);
        return this;
    }

    /**
     * Add authentication (Basic Auth)
     */
    public APIRequestBuilder basicAuth(String username, String password) {
        request.auth().basic(username, password);
        return this;
    }

    /**
     * Get the RequestSpecification for further customization
     */
    public RequestSpecification getRequest() {
        return request;
    }

    /**
     * Build and get RequestSpecification
     */
    public RequestSpecification build() {
        return request;
    }
}

