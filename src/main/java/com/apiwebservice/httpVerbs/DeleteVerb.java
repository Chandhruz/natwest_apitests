package com.apiwebservice.httpVerbs;

import io.restassured.response.Response;
import lombok.Getter;

@Getter
public class DeleteVerb extends BaseVerb{


    private Response response;

    public void setResponse(Response response) {
        this.response = response;
    }

    public Response delete(String endpoint, String bodyMessage){
        response = initialiseApi()
                .when()
                .body(bodyMessage)
                .delete(endpoint);
        return response;
    }


    public Response delete(String endpoint){
        response = initialiseApi()
                .when()
                .delete(endpoint);
        return response;
    }

}
