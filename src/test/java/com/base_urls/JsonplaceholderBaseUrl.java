package com.base_urls;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.Before;

public class JsonplaceholderBaseUrl {

    // This class is created to prevent repetition of pre-conditions (url, token, headers, content type)

    protected RequestSpecification spec;


    @Before
    public void setUp(){
        String baseUrl = "https://jsonplaceholder.typicode.com";

        spec = new RequestSpecBuilder().setBaseUri(baseUrl).setContentType(ContentType.JSON).build();
    }


}
