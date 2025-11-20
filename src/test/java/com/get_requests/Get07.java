package com.get_requests;

import com.base_urls.HerokuAppBaseUrl;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertEquals;

public class Get07 extends HerokuAppBaseUrl {

    /*
     Given
            https://restful-booker.herokuapp.com/booking/3192
        When
            User send a GET request to the URL
        Then
            HTTP Status Code should be 200
        And
            Response content type is “application/json”
        And
            Response body should be like;
                      {
                        "firstname": "Jane",
                        "lastname": "Smith",
                        "totalprice": 999,
                        "depositpaid": true,
                        "bookingdates": {
                            "checkin": "2025-12-10",
                            "checkout": "2025-12-24"
                        },
                        "additionalneeds": "Breakfast"
                    }
     */


    @Test
    public void get07(){
        // Set the endpoint
       // String endpoint = "https://restful-booker.herokuapp.com/booking/2590"; // NOT RECOMMENDED

        spec.pathParams("first", "booking", "second", 2590); //RECOMMENDED => set base url in a separate class, call it here using spec and set path params
        // Set the Payload

        // Send the request and get the response
        Response response = given(spec).when().get("{first}/{second}");
        response.prettyPrint();

        // Make Assertions
        // 1st way: using matchers ( equalTo() )
        response.
                then().
                statusCode(200).
                contentType(ContentType.JSON).
                body("firstname", equalTo("Jane"),
                        "lastname", equalTo("Smith"),
                        "totalprice", equalTo(999),
                        "depositpaid", equalTo(true),
                        "bookingdates.checkin" , equalTo("2025-12-10"),
                        "bookingdates.checkout", equalTo("2025-12-24"),
                        "additionalneeds", equalTo("Breakfast"));


        // using matchers (is() method)
        response.
                then().
                statusCode(200).
                contentType(ContentType.JSON).
                body("firstname", is("Jane"),
                        "lastname", is("Smith"),
                        "totalprice", is(999),
                        "depositpaid", is(true),
                        "bookingdates.checkin" , is("2025-12-10"),
                        "bookingdates.checkout", is("2025-12-24"),
                        "additionalneeds", is("Breakfast"));



        /* NOTE: We have multiple ways of extracting data from response
                 i.  asString() method => changes data type of response into String
                 ii. JsonPath() method => changes data type of response into JsonPath
                 iii. Maps
                 iv. POJO Class
         */

        // 2nd way: using JsonPath
        JsonPath jsonPath = response.jsonPath();
//        String firstName = jsonPath.getString("firstname");
//        String lastName = jsonPath.getString("lastname");
//        int totalPrice = jsonPath.getInt("totalprice");
//        boolean depositPaid = jsonPath.getBoolean("depositpaid");
//
//        assertEquals("Jane", firstName);
        assertEquals("Jane", jsonPath.getString("firstname"));
        assertEquals("Smith", jsonPath.getString("lastname"));
        assertEquals(999, jsonPath.getInt("totalprice"));
        assertEquals(true, jsonPath.getBoolean("depositpaid"));
        assertEquals("2025-12-10", jsonPath.getString("bookingdates.checkin"));
        assertEquals("2025-12-24", jsonPath.getString("bookingdates.checkout"));
        assertEquals("Breakfast", jsonPath.getString("additionalneeds"));

    }


}
