package com.apiwebservice.httpVerbs;

import io.restassured.response.Response;
import lombok.Getter;
import lombok.Setter;

@Setter
public class PutVerb extends BaseVerb {

    private Response response;

    public Response update(String endpoint, String bodyMessage){
        response = initialiseApi()
                .when()
                .body(bodyMessage)
                .put(endpoint);
        return response;
    }
}
