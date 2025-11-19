package datafactory;

import models.request.JsonPlaceModelRequestPOST;

public class JasonPlaceDataFactoryPOST {
    private JsonPlaceModelRequestPOST request;

    public JasonPlaceDataFactoryPOST(JsonPlaceModelRequestPOST requestBody){
        request = requestBody;
    }

    public JasonPlaceDataFactoryPOST setTitle(String title){
        request.setTitle(title);
        return this;
    }

    public JasonPlaceDataFactoryPOST setBody(String body){
        request.setBody(body);
        return this;
    }

    public JsonPlaceModelRequestPOST createRequest(){
        return request;
    }
}