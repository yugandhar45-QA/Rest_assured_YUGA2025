package EndPoints;

/*
Swagger URI = https://petstore.swagger.io
create user (post)= https://petstore.swagger.io/v2/user/{username}
get user (Get)= https://petstore.swagger.io/v2/user/{username}
update user (put) = https://petstore.swagger.io/v2/user/{username}
delete user (delete) = https://petstore.swagger.io/v2/user/{username}


 */

public class Routes {

   public static String base_url = "https://petstore.swagger.io/v2";

   //user

    public static  String Post_url = base_url + "/user";
    public static  String Get_url = base_url + "/user/{username}";
    public static  String Update_url = base_url + "/user/{username}";
    public static  String Delete_url = base_url + "/user/{username}";

    //store

    //pet

}
