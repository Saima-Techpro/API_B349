package com.get_requests;

import io.restassured.response.Response;
import org.junit.Test;
import static org.hamcrest.CoreMatchers.containsString;
import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.not;
import static org.junit.Assert.*;

public class Get04 {

       /*
    Given
           https://restful-booker.herokuapp.com/booking/1
       When
           User send a GET Request to the url
       Then
           HTTP Status code should be 404
       And
           Status Line should be HTTP/1.1 404 Not Found
       And
           Response body contains "Not Found"
       And
           Response body does not contain "TechProEd"
       And
           Server is "Heroku"
     */


    @Test
    public void get04(){

//        1. Set the Endpoint

        String endpoint = "https://restful-booker.herokuapp.com/booking/0";
//        2. Set the payload
//        3. Send the request and get the response

        Response response = given().when().get(endpoint);
        response.prettyPrint();

//        4. Make assertions
//        API Hard Assertions
        response.
                then().
                statusCode(404).
                statusLine("HTTP/1.1 404 Not Found").
                body(containsString("Not Found")).
                body(not(containsString("TechPro"))).header("Server", "Heroku");

        // Junit Hard Assertions
        assertEquals(404, response.statusCode());
        assertEquals("HTTP/1.1 404 Not Found", response.statusLine());

        // Change response data type to String
        assertTrue(response.asString().contains("Not Found"));
        assertFalse(response.asString().contains("TechPro"));
        assertEquals("Heroku", response.header("Server"));


    }
}
