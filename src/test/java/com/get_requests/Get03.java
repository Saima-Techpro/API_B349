package com.get_requests;


import io.restassured.http.ContentType;
import io.restassured.response.*;

import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.not;
import static org.junit.Assert.*;

public class Get03 {
    /*
    Given
        User goes to https://petstore.swagger.io/v2/pet/0
    When
        User sends GET request to this endpoint
    Then
        HTTP Status code is 404
    And
        Content Type is "application/json"
    And
        Status Line is "HTTP/1.1 404 Not Found"
    And
        The response body should contain "Pet not found"
    And
        The response body should NOT contain "TechPro"
    And
        Server value should be "Jetty(9.2.9.v20150224)"

     */
    @Test
    public void get03(){
        // 1. Set the Endpoint
        String endpoint = "https://petstore.swagger.io/v2/pet/0";
        // 2. Set the payload (NOT required for GET requests)
        // 3. Send the request and get the response
        Response response = given().when().get(endpoint);
        response.prettyPrint();



        // 4. Make Assertions
        // API Hard assertions:
        response.
                then().
                statusCode(404).
                contentType(ContentType.JSON).
                statusLine("HTTP/1.1 404 Not Found").
                body(containsString("Pet not found")).
                body(not(containsString("TechPro")))
                .header("server", "Jetty(9.2.9.v20150224)");


        // Junit Assertions
        assertEquals(404, response.statusCode());
        assertEquals("application/json", response.contentType());
        assertEquals("HTTP/1.1 404 Not Found" , response.statusLine());
        assertTrue(response.asString().contains("Pet not found"));
        assertFalse(response.asString().contains("TechPro"));


        // In TestNG, we have 3rd type of assertions too => Soft Assertion but not Junit
        // NOTE: You should use ONLY ONE type of assertions


    }
}
