package test;
import EndPoints.userEndPoints;
import PayLoad.*;

import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class user_test {
    // post ,get, put ,delete

    Faker faker ;
    user_Payload user_Payload;

    public Logger logger;

    @BeforeClass
    public void setup(){
        faker = new Faker();
        user_Payload = new user_Payload();
        user_Payload.setId(faker.idNumber().hashCode());
        user_Payload.setFirstName(faker.name().firstName());
        user_Payload.setEmail(faker.internet().emailAddress());
        user_Payload.setUsername(faker.name().name());
        user_Payload.setLastName(faker.name().lastName());
        user_Payload.setPhone(faker.phoneNumber().cellPhone());
        user_Payload.setUserStatus(1);
        user_Payload.setPassword(faker.internet().password());

        //logs

        logger = LogManager.getLogger(this.getClass());


    }

    @Test(priority = 1)
    // In test/user_test.java - change the test call to pass the POJO instance
    public void testPostUser(){
        logger.info("creating the user");
        Response response = userEndPoints.create_user(user_Payload);
        response.then().log().all();
    }

    @Test(priority = 2)
    public void testGetuser(){

        Response response = userEndPoints.get_user(this.user_Payload.getUsername());
        response.then().log().all();
        Assert.assertEquals(response.statusCode(),200);
    }

    @Test(priority = 3)
    public void testUpdateuser(){
        // save the original username (path param) before changing the payload
        String originalUsername = this.user_Payload.getUsername();

        // update payload fields
        user_Payload.setFirstName(faker.name().firstName());
        user_Payload.setEmail(faker.internet().emailAddress());
        user_Payload.setUsername(faker.name().username());

        // call the correct update method (PUT) using the original username as path param
        Response response = userEndPoints.update_user(originalUsername, user_Payload);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);

        // verify the update by fetching the user (use new username from payload if you changed it)
        Response getResponse = userEndPoints.get_user(this.user_Payload.getUsername());
        getResponse.then().log().all();
        Assert.assertEquals(getResponse.getStatusCode(), 200);
        Assert.assertEquals(getResponse.jsonPath().getString("firstName"), this.user_Payload.getFirstName());
    }

    @Test(priority = 4)
    public void testDeleteUser(){

        Response response = userEndPoints.delete_user(this.user_Payload.getUsername());
        Assert.assertEquals(response.getStatusCode(),200);
    }

}
