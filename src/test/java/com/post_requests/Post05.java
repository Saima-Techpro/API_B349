package com.post_requests;

import com.base_urls.JsonplaceholderBaseUrl;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pojos.JsonPlaceHolderPojo;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static com.utils.JsonPlaceHolderTestData.jsonPlaceHolderMapper;
import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class Post05 extends JsonplaceholderBaseUrl {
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
    public void post05() throws JsonProcessingException {

        // Set the endpoint
        spec.pathParam("first", "todos");

        // Set the payload
        // using String
//        String payload = "{\n" +
//                "            \"userId\": 66,\n" +
//                "            \"title\": \"Do your Homework\",\n" +
//                "            \"completed\": true\n" +
//                "         }";
        // using Map
        Map<String, Object> mapPayload = jsonPlaceHolderMapper(66, "Do your Homework", true);
        System.out.println("mapPayload = " + mapPayload);

        // using Pojo
        JsonPlaceHolderPojo pojoPayload = new JsonPlaceHolderPojo(66, "Do your Homework", true);
        System.out.println("pojoPayload = " + pojoPayload);



        // Send the request and get the response
        Response response = given(spec).when().body(pojoPayload).post("{first}");
        response.prettyPrint();

        // Make assertions
        // De-serialization
        // 1st way:
       //  System.out.println("response.as String= " + response.asString());

        // 2nd way:
        JsonPath jsonPath = response.jsonPath();
        System.out.println("jsonPath = " + jsonPath.getString("title"));

        // 3rd way:
        System.out.println(response.as(HashMap.class));

        // 4th way: RECOMMENDED
        System.out.println("response as Pojo = " + response.as(JsonPlaceHolderPojo.class));

        // 5th way: ObjectMapper with Map
//        ObjectMapper objectMapper = new ObjectMapper();
//        objectMapper.readValue(response.asString(), HashMap.class );

        Map<String, Object> actualData =  new ObjectMapper().readValue(response.asString(), HashMap.class);
        assertEquals(201, response.statusCode());
        assertEquals(pojoPayload.getUserId(), actualData.get("userId"));
        assertEquals(pojoPayload.getTitle(), actualData.get("title"));
        assertEquals(pojoPayload.getCompleted(), actualData.get("completed"));

        // NOTE: Ideally speaking, both data types ,for expected and actual, should be the same

        assertEquals(mapPayload.get("userId"), actualData.get("userId"));
        assertEquals(mapPayload.get("title"), actualData.get("title"));
        assertEquals(mapPayload.get("completed"), actualData.get("completed"));

    }
}
