package client;

import pojo.User;
import io.restassured.response.Response;

import java.util.List;

import static endpoints.UserEndpoints.*;
import static io.restassured.RestAssured.given;
import static client.BaseApiClient.getBaseRequestV2;

public class UserClient {

    public Response getUser(String username) {
        return given()
                .spec(getBaseRequestV2())
                .when()
                .get(userByUsername(username));
    }

    public Response getLogin(String username, String password) {
        return given()
                .queryParam("username", username)
                .queryParam("password", password)
                .spec(getBaseRequestV2())
                .when()
                .get(userLogin());
    }

    public Response getLogout() {
        return given()
                .spec(getBaseRequestV2())
                .when()
                .get(userLogout());
    }

    public Response deleteUser(String username) {
        return given()
                .spec(getBaseRequestV2())
                .when()
                .delete(userByUsername(username));
    }

    public Response putUser(String username, User user) {
        return given()
                .spec(getBaseRequestV2())
                .body(user)
                .when()
                .put(userByUsername(username));
    }

    public Response postUser(User user) {
        return given()
                .spec(getBaseRequestV2())
                .body(user)
                .when()
                .post(USER_ENDPOINT);
    }


    public Response postUserWithList(List<User> users) {
        return given()
                .spec(getBaseRequestV2())
                .body(users)
                .when()
                .post(userWithList());
    }

    public Response postUserWithArray(User[] users) {
        return given()
                .spec(getBaseRequestV2())
                .body(users)
                .when()
                .post(userWithArray());
    }
}