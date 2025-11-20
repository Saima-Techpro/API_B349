package com.post_requests;

import com.base_urls.JsonplaceholderBaseUrl;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class Post02 extends JsonplaceholderBaseUrl {

    /*
    Given
      1) https://jsonplaceholder.typicode.com/todos
      2)  {
            "userId": 55,
            "title": "Tidy your room",
            "completed": false
         }
      3) Content type should be json
   When
       I send POST Request to the Url

   Then
       Status code is 201
   And
       response body is like
                    {
                       "userId": 55,
                       "title": "Tidy your room",
                       "completed": false,
                       "id": 201
                     }

NOTE: for payload {"userId": 55, "title": "Tidy your room", "completed": false}
     */

    @Test
    public void post02(){
        // Set the endpoint
        spec.pathParam("first", "todos");

        // Set the payload => this is the data that you want to send / save on the server
        /* NOTE:
         We can set the payload in different ways:
         i. as String payload => NOT RECOMMENDED
         ii. as Map => RECOMMENDED
         iii. as POJO => Highly RECOMMENDED
         */

//        String payload = "{\"userId\": 55, \"title\": \"Tidy your room\", \"completed\": false}";

        Map<String, Object> payload = new HashMap<>();
        payload.put("userId", 55);
        payload.put("title", "Tidy your room");
        payload.put("completed", false);

        System.out.println("payload = " + payload);

        // Send the request and get the response
        Response response = given(spec).when().body(payload).post("{first}");

        // NOTE: Serialization: We need a serializer to convert Java object (like maps) to JSON
        // Converting Java object to JSON is called Serialization
        // So use JSON serializer like Jackson (Databind)
        response.prettyPrint();


        // Make assertions
        assertEquals(201, response.statusCode());

        // 1st way: Extract the data from response using JsonPath
        JsonPath jsonPath = response.jsonPath();

        assertEquals(payload.get("userId"), jsonPath.getInt("userId"));
        assertEquals(payload.get("title"), jsonPath.getString("title"));
        assertEquals(payload.get("completed") , jsonPath.getBoolean("completed"));

        int id = jsonPath.getInt("id");
        System.out.println("id = " + id);

        // NOTE: We do NOT verify ids because in real projects, ids are set by the system dynamically



        // 2nd way: Extract the data from response using Map - RECOMMENDED
        // RECOMMENDED because we should change the response data type back to the same data type which we used for payload
        // De-Serialization : Converting JSON data back to Java object is called De-Serialization
        Map<String, Object> actualData = response.as(HashMap.class); // de-serializing
        System.out.println("actualData = " + actualData);

        // Make assertions
        assertEquals(201, response.statusCode());

        assertEquals(payload.get("userId"), actualData.get("userId"));
        assertEquals(payload.get("title"), actualData.get("title"));
        assertEquals(payload.get("completed") , actualData.get("completed"));

//        int id = actualData.get("id");
//        System.out.println("id = " + id);


    }
}
