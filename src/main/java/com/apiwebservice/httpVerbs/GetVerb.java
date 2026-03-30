package com.apiwebservice.httpVerbs;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import lombok.Getter;

@Getter
public class GetVerb extends BaseVerb {

    private  Response response;

    public Response callOn(String endpoint){
        response = initialiseApi()
                .when()
                .get(endpoint);
        return response;
    }

    public Response callWith(RequestSpecification specification, String endpoint) {
        response = specification
                .when()
                .get(endpoint);
        return response;
    }
}

