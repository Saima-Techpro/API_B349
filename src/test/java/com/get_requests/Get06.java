package com.get_requests;

import com.base_urls.JsonplaceholderBaseUrl;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class Get06 extends JsonplaceholderBaseUrl {
      /*
    Given
                 https://jsonplaceholder.typicode.com/todos
             And
                 Accept type is “application/json”
             When
                  I send a GET request to the Url
             Then
                 HTTP Status Code should be 200
             And
                 Response format should be "application/json"
             And
                 There should be 200 todos
             And
                 "quis eius est sint explicabo" should be one of the todos title
             And
                 2, 7, and 9 should be among the userIds
     */

    @Test
    public void get06(){
        // 1. Set Endpoint
//        String endpoint  =  "https://jsonplaceholder.typicode.com/todos"; // NOT RECOMMENDED
//        NOTE: It is recommended to keep testing data like urls, login credentials etc. in separate classes , files
//        So, we'll use BaseUrl class to store url

        spec.pathParam("first", "todos");


        // 2. Set the Payload
        // 3. Send the request and get the response
        Response response = given(spec).when().get("{first}");
        response.prettyPrint();


        // 4. Make Assertions
        response.then().statusCode(200).contentType(ContentType.JSON);

        // Response body returns a list of jsons
        // 1. check its size using hasSize() method
        // 2. check if given title exists => hasItem() method
        // 3. check id given ids exist => hasItems() method for multiple items

        response.
                then().
                body("", hasSize(200) , "title", hasItem("quis eius est sint explicabo"),
                        "userId", hasItems(2, 7, 9));

    }
}
