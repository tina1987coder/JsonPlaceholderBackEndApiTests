package datafactory;

import models.request.JsonPlaceModelRequestPUT;

public class JasonPlaceDataFactoryPUT {
    private JsonPlaceModelRequestPUT request;

    public JasonPlaceDataFactoryPUT(JsonPlaceModelRequestPUT requestBody){
        request = requestBody;
    }

    public JasonPlaceDataFactoryPUT setTitle(String title){
        request.setTitle(title);
        return this;
    }

    public JasonPlaceDataFactoryPUT setBody(String body){
        request.setBody(body);
        return this;
    }

    public JsonPlaceModelRequestPUT createRequest(){
        return request;
    }
}
