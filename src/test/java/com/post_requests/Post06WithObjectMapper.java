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
import static com.utils.ObjectMapperUtils.convertJsonToJava;
import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class Post06WithObjectMapper extends JsonplaceholderBaseUrl {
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

        // Set the payload using Map

//        Map<String, Object> mapPayload = new HashMap<>();
//        mapPayload.put("userId", 66);
//        mapPayload.put("title", "Do your Homework");
//        mapPayload.put("completed", true);
//        System.out.println("mapPayload = " + mapPayload);

        // OR by using the Reusable methods
        Map<String, Object> mapPayload = jsonPlaceHolderMapper(66, "Do your Homework", true);
        System.out.println("mapPayload = " + mapPayload);


        // Send the request and get the response
        Response response = given(spec).when().body(mapPayload).post("{first}");
        response.prettyPrint();

        // Make assertions
        // De-serialization

        // With ObjectMapper
//        Map<String, Object> actualData =  new ObjectMapper().readValue(response.asString(), HashMap.class);
//        System.out.println("actualData = " + actualData);

        // OR by using the Reusable methods

        Map<String, Object> actualData = convertJsonToJava(response.asString(), HashMap.class);
        System.out.println("actualData = " + actualData);


        // NOTE: Ideally speaking, both data types ,for expected and actual, should be the same

        assertEquals(mapPayload.get("userId"), actualData.get("userId"));
        assertEquals(mapPayload.get("title"), actualData.get("title"));
        assertEquals(mapPayload.get("completed"), actualData.get("completed"));

    }
}
