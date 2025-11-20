package com.post_requests;

import com.base_urls.HerokuAppBaseUrl;
import io.restassured.response.Response;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.junit.Assert.assertEquals;

public class Post03 extends HerokuAppBaseUrl {

     /*
    Given
        1) https://restful-booker.herokuapp.com/booking
        2) {
            "firstname" : "Jim",
            "lastname" : "Brown",
            "totalprice" : 999,
            "depositpaid" : true,
            "bookingdates" : {
                "checkin" : "2025-12-12",
                "checkout" : "2025-12-24"
            },
            "additionalneeds" : "Extra pillows please"
        }
    When
        I send POST Request to the Url
    Then
        Status code is 200
        And response body should be like {
                                        "bookingid": 4809,
                                        "booking": {
                                            "firstname": "Jim",
                                            "lastname": "Brown",
                                            "totalprice": 999,
                                            "depositpaid": true,
                                            "bookingdates": {
                                                "checkin" : "2025-12-12",
                                                 "checkout" : "2025-12-24"
                                            },
                                            "additionalneeds": "Extra pillows please"
                                        }
                                    }
     */

    @Test
    public void post03(){

        // Set the endpoint
        spec.pathParam("first", "booking");


        // Set map for inner json
        Map<String, Object> datesMap = new HashMap<>();
        datesMap.put("checkin", "2025-12-12");
        datesMap.put("checkout", "2025-12-24");
        System.out.println("datesMap = " + datesMap);


        // Set the payload (set map for outer json)
        Map<String, Object> payload = new HashMap<>();
        payload.put("firstname", "Jim");
        payload.put("lastname", "Brown");
        payload.put("totalprice", 999);
        payload.put("depositpaid", true);
        payload.put("bookingdates", datesMap);
        payload.put("additionalneeds", "Extra pillows please");
        System.out.println("payload = " + payload);

        // Send the request and get the response
        // Serialization => converted Java object (map) to JSON
        Response response = given(spec).when().body(payload).post("{first}");
        response.prettyPrint();

        // Make Assertions
        // 1st way: API assertions using single body()
        response.
                then().
                statusCode(200).
                body("booking.firstname", equalTo("Jim"),
                        "booking.lastname", equalTo("Brown"),
                        "booking.totalprice", equalTo(999),
                        "booking.depositpaid", equalTo(true),
                        "booking.bookingdates.checkin", equalTo("2025-12-12"),
                        "booking.bookingdates.checkout", equalTo("2025-12-24"),
                        "booking.additionalneeds", equalTo("Extra pillows please"));



        // 2nd way: shouldn't use hard coding
        response.
                then().
                statusCode(200).
                body("booking.firstname", equalTo(payload.get("firstname")),
                        "booking.lastname", equalTo(payload.get("lastname")),
                        "booking.totalprice", equalTo(payload.get("totalprice")),
                        "booking.depositpaid", equalTo(payload.get("depositpaid")),
                        "booking.bookingdates.checkin", equalTo(datesMap.get("checkin")),
                        "booking.bookingdates.checkout", equalTo(datesMap.get("checkout")),
                        "booking.additionalneeds", equalTo(payload.get("additionalneeds")));

        // 3rd way: using assertEquals() and jsonPath()  = HW



        // 4th way: using assertEquals() and map
        // De-serialization => changing JSON object back to Java object (map)
        Map <String, Object> actualData = response.as(HashMap.class); // de-serialized
        assertEquals(200, response.statusCode());
        assertEquals(payload.get("firstname"), ( (Map) actualData.get("booking")).get("firstname"));
        assertEquals(payload.get("lastname") , ( (Map) actualData.get("booking")).get("lastname"));
        assertEquals(payload.get("totalprice"), ((Map) actualData.get("booking")).get("totalprice"));
        assertEquals(payload.get("depositpaid"), ((Map) actualData.get("booking")).get("depositpaid"));
        assertEquals(payload.get("additionalneeds") , ((Map) actualData.get("booking")).get("additionalneeds"));
        assertEquals(datesMap.get("checkin"), ( (Map) ((Map) actualData.get("booking")).get("bookingdates")).get("checkin"));
        assertEquals(datesMap.get("checkout"), ((Map) ((Map) actualData.get("booking")).get("bookingdates")).get("checkout"));


        // 5th way: Using POJO class

    }

}
