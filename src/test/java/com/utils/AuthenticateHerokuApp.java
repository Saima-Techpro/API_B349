package com.utils;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AuthenticateHerokuApp {

//    public static void main(String[] args) {
//        System.out.println(generateToken());
//    }

    public static String generateToken(){
        String credentials = "{\n" +
                "    \"username\" : \"admin\",\n" +
                "    \"password\" : \"password123\"\n" +
                "}";
        Response response = given().when().body(credentials).contentType(ContentType.JSON).post("https://restful-booker.herokuapp.com/auth");
        return response.jsonPath().getString("token");
    }
}
/*
{
    "username" : "admin",
    "password" : "password123"
}
 */