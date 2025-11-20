package com.patch_requests;

import com.base_urls.JsonplaceholderBaseUrl;
import io.restassured.response.Response;
import org.junit.Test;

import java.util.Map;

import static com.utils.JsonPlaceHolderTestData.jsonPlaceHolderMapper;
import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class Patch01 extends JsonplaceholderBaseUrl {

      /*
    Given
      1) https://jsonplaceholder.typicode.com/todos/72
      2)  {
             "title": "Read your storybook"
            }
      3) Content type should be json
   When
       I send PATCH Request to the Url

   Then
       Status code is 200
   And
       response body is like
                    {
                     "userId": 4,
                     "id": 72,
                     "title": "Read your storybook",
                    "completed": false
                    }

     */

    @Test
    public void patch01(){
        // Set the endpoint
        spec.pathParams("first", "todos", "second", 72);

        // Set the payload
        Map<String, Object>  payload = jsonPlaceHolderMapper(4, "Read your storybook", false);
        System.out.println("payload = " + payload);

        // Send the request and get the response
        Response response = given(spec).when().body(payload).patch("{first}/{second}");
        response.prettyPrint();

        // Make Assertions
        Map<String, Object>  actualData =response.as(Map.class);

        assertEquals(200, response.statusCode());
        assertEquals(payload.get("userId"), actualData.get("userId"));
        assertEquals(payload.get("title"), actualData.get("title"));
        assertEquals(payload.get("completed") , actualData.get("completed"));
    }
}
