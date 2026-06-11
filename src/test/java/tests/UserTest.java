package tests;

import pojo.User;
import client.UserClient;
import pojo.ResponseCode;
import org.junit.jupiter.api.Test;

import java.util.List;

import static builder.UserFactory.createUser;

public class UserTest {

    private final UserClient userClient;

    public UserTest() {
        userClient = new UserClient();
    }

    @Test
    void getUser() {
        userClient.getUser("testabc123")
                .then()
                .statusCode(200)
                .extract().response();
    }

    @Test
    void getLogin() {
        userClient.getLogin("string", "string")
                .then()
                .statusCode(200)
                .extract().response();
    }

    @Test
    void getLogout() {
        ResponseCode responseCode = userClient.getLogout()
                .then()
                .statusCode(200)
                .extract().as(ResponseCode.class);
    }

    @Test
    void deleteUser() {
        userClient.deleteUser("string")
                .then()
                .statusCode(200)
                .extract().response();
    }

    @Test
    void putUser() {
        userClient.putUser("string", createUser(2L, "testabc123", "Adam", "Nowak", "nowak@gmail.com", "test", "123456789", 0))
                .then()
                .statusCode(200);
    }

    @Test
    void postUser() {
        userClient.postUser(createUser(3L, "testabc321", "Adam", "Kowalski", "kowalski@gmail.com", "test", "123456789", 0))
                .then()
                .statusCode(200);
    }

    @Test
    void postUserWithList() {
        User user = createUser(3L, "testabc321", "Adam", "Kowalski", "kowalski@gmail.com", "test", "123456789", 0);
        User user1 = createUser(4L, "testabc123", "Kamil", "Kowalski", "kowalski@gmail.com", "test", "123456789", 0);

        userClient.postUserWithList(List.of(user, user1))
                .then()
                .statusCode(200);
    }

    @Test
    void postUserWithArray() {
        User user = createUser(3L, "testabc321", "Adam", "Kowalski", "kowalski@gmail.com", "test", "123456789", 0);
        User user1 = createUser(4L, "testabc123", "Kamil", "Kowalski", "kowalski@gmail.com", "test", "123456789", 0);
        User[] users = {user, user1};
        userClient.postUserWithArray(users)
                .then()
                .statusCode(200);
    }
}