package com.get_requests;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Test;
import org.assertj.core.api.SoftAssertions;
import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;

public class Get05 {
      /*
    Given
                https://jsonplaceholder.typicode.com/todos/23
            When
                User send GET Request to the URL
            Then
                HTTP Status Code should be 200
            And
                Response format should be “application/json”
            And
                “title” is “et itaque necessitatibus maxime molestiae qui quas velit”,
            And
                “completed” is false
            And
                “userId” is 2
     */

    @Test
    public void get05(){
        // 1. Set Endpoint
        String endpoint = "https://jsonplaceholder.typicode.com/todos/23";

        // 2. Set the Payload
        // 3. Send the request and get the response
        Response response = given().when().get(endpoint);
        response.prettyPrint();

        // 4. Make Assertions

        // Hard API Assertions (using multiple body() methods)
        response.then().statusCode(200).contentType(ContentType.JSON);
        response.then().body("title", equalTo("et itaque necessitatibus maxime molestiae qui quas velit"));
        response.then().body("userId", equalTo(2));
        response.then().body("completed", equalTo(false));

        // Hard API Assertions (using single body() method)
        response.
                then().
                statusCode(200).
                contentType(ContentType.JSON).
                body("title", equalTo("et itaque necessitatibus maxime molestiae qui quas velit"),
                        "userId", equalTo(2),
                        "completed", equalTo(false));




        // For Soft API Assertions, we need to add assertJ dependency to pom.xml file
        // Create SoftAssertions object
        // Use that object for assertions

//        SoftAssertions softly = new SoftAssertions();
//        softly.assertThat(response.jsonPath().getString("title"))
//                .isEqualTo("et itaque necessitatibus molestiae qui quas velit");
//        softly.assertThat(response.jsonPath().getInt("userId"))
//                .isEqualTo(2);
//        softly.assertThat(response.jsonPath().getBoolean("completed"))
//                .isFalse();
//
//        softly.assertAll(); // shows all failures together







    }

}
