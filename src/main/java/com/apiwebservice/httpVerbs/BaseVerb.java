package com.apiwebservice.httpVerbs;


import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class BaseVerb {

    private RequestSpecification requestSpec;

    public RequestSpecification initialiseApi() {
        this.requestSpec = given()
                .accept("application/json")
                .contentType(ContentType.JSON)
                .log().ifValidationFails();
        return requestSpec;
    }

    public RequestSpecification initialiseApi(ContentType contentType){
        this.requestSpec = given()
                .accept("application/xml")
                .contentType(contentType)
                .log().ifValidationFails();
        return requestSpec;
    }
}
