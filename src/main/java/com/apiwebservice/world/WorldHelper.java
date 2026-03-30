package com.apiwebservice.world;

import com.apiwebservice.httpVerbs.DeleteVerb;
import com.apiwebservice.httpVerbs.GetVerb;
import com.apiwebservice.httpVerbs.PostVerb;
import com.apiwebservice.httpVerbs.PutVerb;

public class WorldHelper {

    private static GetVerb getVerb;
    private static PostVerb postVerb;
    private static PutVerb putVerb;
    private static DeleteVerb deleteVerb;


    public GetVerb getVerb(){
        if(getVerb == null){
            getVerb = new GetVerb();
        }
        return getVerb;
    }

    public PostVerb postVerb() {
        if(postVerb == null){
            postVerb = new PostVerb();
        }
        return postVerb;
    }

    public PutVerb putVerb() {
        if(putVerb == null){
            putVerb = new PutVerb();
        }
        return putVerb;
    }

    public DeleteVerb deleteVerb(){
        if(deleteVerb == null){
            deleteVerb = new DeleteVerb();
        }
        return deleteVerb;
    }
}
