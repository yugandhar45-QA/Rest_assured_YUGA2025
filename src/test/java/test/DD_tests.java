package test;

import EndPoints.userEndPoints;
import PayLoad.user_Payload;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utilities.DataProviders;

public class DD_tests {

    @Test(priority = 1,
            dataProvider = "Data",
            dataProviderClass = DataProviders.class)
    public void testPostUser(String ID,
                             String FirstName,
                             String LastName,
                             String Username,
                             String Email,
                             String Phone,
                             String UserStatus,
                             String Password) {

        user_Payload userPayload = new user_Payload();

        userPayload.setId(Integer.parseInt(ID));
        userPayload.setFirstName(FirstName);
        userPayload.setLastName(LastName);
        userPayload.setUsername(Username);
        userPayload.setEmail(Email);
        userPayload.setPhone(Phone);
        userPayload.setUserStatus(Integer.parseInt(UserStatus));
        userPayload.setPassword(Password);

        Response response = userEndPoints.create_user(userPayload);
        response.then().log().all();

    }

    @Test(priority = 2,dataProvider = "UserNames",dataProviderClass = DataProviders.class)
    public void testDeleteUserByname(String Username){

        Response response = userEndPoints.delete_user(Username);
        response.statusCode();
        Assert.assertEquals(response.getStatusCode(),200);


    }

}
