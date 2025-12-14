package EndPoints;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

import PayLoad.user_Payload;

import java.util.ResourceBundle;


public class userEndPoints {


//    static ResourceBundle getURl()
//    {
//        //load the properties file
//        ResourceBundle routes = ResourceBundle.getBundle("routes");
//        return routes;
//    }

    public static Response create_user(user_Payload payload){
//       the commented thing realted to the properties file
//        getURl().getString("user.post");
        Response response = given()
                .contentType(ContentType.JSON)
                .accept("application/json")
                .body(payload)
                .when()
                .post(Routes.Post_url);
        //.get(Routes.get_Url)

        return response;

    }

    public static Response get_user(String username){
        Response response = given().pathParam("username",username)

                .when()
                .get(Routes.Get_url);

        return response;

    }

    public static Response update_user(String username, user_Payload payload){
        Response response = given()
                .pathParam("username", username)
                .contentType(ContentType.JSON)
                .accept("application/json")
                .body(payload)
                .when()
                .put(Routes.Update_url);

        return response;
    }

    public static Response delete_user(String username){
        Response response = given()
                .pathParam("username", username)
                .when()
                .delete(Routes.Delete_url);

        return response;
    }

}
