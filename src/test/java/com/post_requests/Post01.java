package com.post_requests;

import com.base_urls.JsonplaceholderBaseUrl;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class Post01 extends JsonplaceholderBaseUrl {
    /*
    Given
      1) https://jsonplaceholder.typicode.com/todos
      2)  {
            "userId": 66,
            "title": "Do your Homework",
            "completed": true
         }
      3) Content type should be json
   When
       I send POST Request to the Url

   Then
       Status code is 201
   And
       response body is like
                    {
                       "userId": 66,
                       "title": "Do your Homework",
                       "completed": true,
                       "id": 201
                     }

     NOTE: use this for payload => {"userId": 66, "title": "Do your Homework", "completed": true}

     */


    @Test
    public void post01(){
        // 1. Set Endpoint
        spec.pathParam("first", "todos");
        // 2. Set the Payload
        // String payload = "{\"userId\": 66, \"title\": \"Do your Homework\", \"completed\": false}";
        String payload = "{\n" +
                "            \"userId\": 66,\n" +
                "            \"title\": \"Do your Homework\",\n" +
                "            \"completed\": true\n" +
                "         }";


        // 3. Send the request and get the response

        Response response = given(spec).when().body(payload).post("{first}");
        response.prettyPrint();


        // 4. Make Assertions
        assertEquals(201, response.statusCode());

        // Use JsonPath to extract data out of response
        JsonPath jsonPath = response.jsonPath();
        assertEquals(66 , jsonPath.getInt("userId"));
        assertEquals("Do your Homework" , jsonPath.getString("title"));
        assertEquals(true, jsonPath.getBoolean("completed"));

    }

}
