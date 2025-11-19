package objectbuilder;

import models.request.JsonPlaceModelRequestPOST;

public class JsonPlaceObjectBuilderPOST {

    public static JsonPlaceModelRequestPOST createBodyForJsonPlacePOST(){
        return JsonPlaceModelRequestPOST.builder()
                .title("Default title")
                .body("Default body")
                .build();
    }
}
