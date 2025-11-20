package com.put_requests;

import com.base_urls.JsonplaceholderBaseUrl;
import io.restassured.response.Response;
import org.junit.Test;

import java.util.Map;

import static com.utils.JsonPlaceHolderTestData.jsonPlaceHolderMapper;
import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class Put01 extends JsonplaceholderBaseUrl {

      /*
    Given
      1) https://jsonplaceholder.typicode.com/todos/72
      2)  {
            "userId": 4,
             "id": 72,
             "title": "Wash the dishes",
             "completed": false
            }
      3) Content type should be json
   When
       I send PUT Request to the Url

   Then
       Status code is 200
   And
       response body is like
                    {
                     "userId": 4,
                     "id": 72,
                     "title": "Wash the dishes",
                    "completed": false
                    }

     */

    @Test
    public void put01(){
        // Set the endpoint
        spec.pathParams("first", "todos", "second", 72);

        // Set the payload
        Map<String, Object>  payload = jsonPlaceHolderMapper(4, "Wash the dishes", false);
        System.out.println("payload = " + payload);

        // Send the request and get the response
        Response response = given(spec).when().body(payload).put("{first}/{second}");
        response.prettyPrint();

        // Make Assertions
        Map<String, Object>  actualData =response.as(Map.class);

        assertEquals(200, response.statusCode());
        assertEquals(payload.get("userId"), actualData.get("userId"));
        assertEquals(payload.get("title"), actualData.get("title"));
        assertEquals(payload.get("completed") , actualData.get("completed"));
    }
}
