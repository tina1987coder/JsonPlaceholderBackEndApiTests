package objectbuilder;

import models.request.JsonPlaceModelRequestPUT;


public class JsonPlaceObjectBuilderPUT {

    public static JsonPlaceModelRequestPUT createBodyForJsonPlacePUT(){
        return JsonPlaceModelRequestPUT.builder()
                .title("Default title")
                .body("Default body")
                .build();
    }
}
