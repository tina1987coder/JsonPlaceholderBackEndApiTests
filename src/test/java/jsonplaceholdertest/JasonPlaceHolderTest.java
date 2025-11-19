package jsonplaceholdertest;

import client.JsonPlaceClient;
import datafactory.JasonPlaceDataFactoryPOST;
import datafactory.JasonPlaceDataFactoryPUT;
import io.restassured.response.Response;
import models.request.JsonPlaceModelRequestPOST;
import models.request.JsonPlaceModelRequestPUT;
import models.response.JsonPlaceModelResponseGET;
import models.response.JsonPlaceModelResponsePOST;
import models.response.JsonPlaceModelResponsePUT;
import org.junit.Test;

import java.util.List;

import static objectbuilder.JsonPlaceObjectBuilderPOST.createBodyForJsonPlacePOST;
import static objectbuilder.JsonPlaceObjectBuilderPUT.createBodyForJsonPlacePUT;
import static org.junit.Assert.*;

public class JasonPlaceHolderTest {

    @Test
    public void getAllPostsTest(){
        Response getResponse = new JsonPlaceClient()
                .getAllPosts();

        List<JsonPlaceModelResponseGET> getResponseList = getResponse
                .body()
                .jsonPath()
                .getList("", JsonPlaceModelResponseGET.class);

        assertEquals(200, getResponse.getStatusCode());
        assertFalse(getResponseList.isEmpty());
    }

    @Test
    public void getSinglePostTest(){
        Response getResponse = new JsonPlaceClient()
                .getSinglePost("1");

        JsonPlaceModelResponseGET getResponseBody = getResponse.body().as(JsonPlaceModelResponseGET.class);

        assertEquals(200, getResponse.statusCode());
        assertEquals("\"eum et est occaecati\"", getResponseBody.getTitle());
        assertEquals("\"ullam et saepe reiciendis voluptatem adipisci\\nsit amet autem assumenda provident rerum culpa\\nquis hic commodi nesciunt rem tenetur doloremque ipsam iure\\nquis sunt voluptatem rerum illo velit\"", getResponseBody.getBody());

    }

    @Test
    public void updatePostDefaultHealthCheckTest(){
        JsonPlaceModelRequestPUT requestPUT = new JasonPlaceDataFactoryPUT(createBodyForJsonPlacePUT())
                .createRequest();

        Response putResponse = new JsonPlaceClient()
                .updatePost(requestPUT, "4");

        assertEquals(200, putResponse.statusCode());

    }


    @Test
    public void updatePostCustomValuesTest(){
        JsonPlaceModelRequestPUT requestPUT = new JasonPlaceDataFactoryPUT(createBodyForJsonPlacePUT())
                .setTitle("custom value for title")
                .setBody("custom value for body")
                .createRequest();


        Response putResponse = new JsonPlaceClient()
                .updatePost(requestPUT, "4");

        JsonPlaceModelResponsePUT response = putResponse.body().as(JsonPlaceModelResponsePUT.class);

        assertEquals(200, putResponse.statusCode());
        assertEquals("custom value for title", response.getTitle());
        assertEquals("custom value for body", response.getBody());

    }

    @Test
    public void postPostDefaultHealthCheckPostTest(){
        JsonPlaceModelRequestPOST requestPOST = new JasonPlaceDataFactoryPOST(createBodyForJsonPlacePOST())
                .createRequest();

        Response postResponse = new JsonPlaceClient()
                .postPost(requestPOST);

        assertEquals(201, postResponse.statusCode());

    }

    @Test
    public void postPostCustomValuesTest(){
        JsonPlaceModelRequestPOST requestPOST = new JasonPlaceDataFactoryPOST(createBodyForJsonPlacePOST())
                .setTitle("\"Makedonija pobedi na svetskoto prvenstvo vo fudbal!\"")
                .setBody("\"Fudbalskata reprezentacijta na Makedonija uspea da izvojuva pobeda nad reprezentacija na Germanija. Krajniot rezultat bese 2-1.\"")
                .createRequest();


        Response postResponse = new JsonPlaceClient()
                .postPost(requestPOST);

        JsonPlaceModelResponsePOST response = postResponse.body().as(JsonPlaceModelResponsePOST.class);

        assertEquals(201, postResponse.statusCode());
        assertEquals("\"Makedonija pobedi na svetskoto prvenstvo vo fudbal!\"", response.getTitle());
        assertEquals("\"Fudbalskata reprezentacijta na Makedonija uspea da izvojuva pobeda nad reprezentacija na Germanija. Krajniot rezultat bese 2-1.\"", response.getBody());

    }



    @Test
    public void deletePostTest(){
        Response deleteResponse = new JsonPlaceClient()
                .deletePost("4");
        assertEquals(200, deleteResponse.getStatusCode());
    }

}
