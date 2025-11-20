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

public class Post07WithObjectMapperAndPojo extends JsonplaceholderBaseUrl {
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

        // Set the payload using Pojo
        JsonPlaceHolderPojo pojoPayload = new JsonPlaceHolderPojo(66, "Do your Homework", true);
        System.out.println("pojoPayload = " + pojoPayload);

        // Send the request and get the response
        Response response = given(spec).when().body(pojoPayload).post("{first}");
        response.prettyPrint();

        // Make assertions
        // De-serialization

        // ObjectMapper and Pojo
        // JsonPlaceHolderPojo actualData =  new ObjectMapper().readValue(response.asString(), JsonPlaceHolderPojo.class);

        // Or use Reusable method
        JsonPlaceHolderPojo actualData = convertJsonToJava(response.asString(), JsonPlaceHolderPojo.class);

        assertEquals(201, response.statusCode());
        // NOTE: Ideally speaking, both data types ,for expected and actual, should be the same
        assertEquals(pojoPayload.getUserId(), actualData.getUserId());
        assertEquals(pojoPayload.getTitle(), actualData.getTitle());
        assertEquals(pojoPayload.getCompleted(), actualData.getCompleted());

    }
}
