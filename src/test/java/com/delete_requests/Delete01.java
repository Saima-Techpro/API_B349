package com.delete_requests;

import com.base_urls.JsonplaceholderBaseUrl;
import io.restassured.response.Response;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static com.utils.JsonPlaceHolderTestData.jsonPlaceHolderMapper;
import static com.utils.ObjectMapperUtils.convertJsonToJava;
import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class Delete01 extends JsonplaceholderBaseUrl {
    /*
    Given
      1) https://jsonplaceholder.typicode.com/todos/72
   When
       I send DELETE Request to the Url
   Then
       Status code is 200
   And
       response body is like {}

     */
    @Test
    public void delete01(){
        // Set the endpoint
        spec.pathParams("first", "todos", "second", 72);

        // Set the payload
        Map<String, Object> payload = jsonPlaceHolderMapper(null,null,null);
        System.out.println("payload = " + payload);

        // Send the request and get the response
        Response response = given(spec).when().delete("{first}/{second}");
        response.prettyPrint();

        // Make Assertions
        assertEquals(200, response.statusCode());

        // De-serialization
        Map<String, Object> actualData =  convertJsonToJava(response.asString(), HashMap.class);
        // 1st way:
        assertEquals(null, actualData.get(0));

        // 2nd way
        assertTrue(actualData.isEmpty());

        // 3rd way:
        assertEquals(payload, actualData);

    }
}
