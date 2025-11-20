package com.get_requests;

import io.restassured.response.Response;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class Get01 {

    /*
    1) We use Postman for manual test of APIs
    2) We use Rest Assured library for automation of API tests
    3) Rest Assured uses Gherkin language for its predefined methods
        - Given   : Precondition , context
        - When    : Actions e.g. get(), post() etc.
        - Then    : Assertions, claims
        - And     : Can be used for "multiple" situations

    There are 4 steps for automating API tests
        1. Set the Endpoint (base url + parameters)
        2. Set the payload (expected data) if required
            (Provide the information that you want to send in POST, PUT, PATCH requests)
        3. Send the request and get the response
        4. Make assertions

     */

    @Test
    public void get01(){
//        1. Set the Endpoint  (base  url : https://petstore.swagger.io/v2 + param : /pet/121)
        String endpoint = "https://petstore.swagger.io/v2/pet/121";


//        2. Set the payload (NOT required for GET and DELETE requests)
//        3. Send the request and get the response

        Response response = given().when().get(endpoint);
        response.print(); // prints the body in Single line
        System.out.println("========================");
        response.prettyPrint();
        System.out.println("========================");
        System.out.println(response.getStatusCode());
        System.out.println(response.getContentType());
        System.out.println(response.getStatusLine());
        System.out.println(response.getSessionId());
        System.out.println(response.getTime());


//        4. Make assertions (Junit Assertions)
        assertEquals(200, response.statusCode() );
        assertEquals("application/json", response.getContentType());
        assertEquals("HTTP/1.1 200 OK", response.getStatusLine());

    }















}
