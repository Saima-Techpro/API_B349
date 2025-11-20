package com.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ObjectMapperUtils {

    /*
    - In this class, we are creating a reusable method that can convert json to java object
    -  <T> T syntax stands for "any data type"
     */


    public static <T> T convertJsonToJava(String str, Class <T> responseJava ){
        try {
            return new ObjectMapper().readValue(str, responseJava);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
