package com.apiwebservice.httpVerbs;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import lombok.Getter;

@Getter
public class PostVerb  extends BaseVerb {

    private Response response;

    public Response createInApi(String endpoint, String messageBody) {
        response = initialiseApi()
                .when()
                .body(messageBody)
                .post(endpoint);
        return response;
    }

    public Response callWith(RequestSpecification specification, String endpoint) {
        response = specification
                    .when()
                    .post(endpoint);
        return response;
    }
}
