package client;

import pojo.Order;
import io.restassured.response.Response;

import static endpoints.StoreEndpoints.*;
import static io.restassured.RestAssured.given;
import static client.BaseApiClient.getBaseRequestV2;

public class StoreClient {

    public Response getInventory() {
        return given()
                .spec(getBaseRequestV2())
                .when()
                .get(inventory());
    }

    public Response getOrderById(int id) {
        return given()
                .spec(getBaseRequestV2())
                .when()
                .get(orderById(id));
    }

    public Response deleteOrder(int id) {
        return given()
                .spec(getBaseRequestV2())
                .when()
                .delete(orderById(id));
    }

    public Response postOrder(Order order) {
        return given()
                .spec(getBaseRequestV2())
                .body(order)
                .when()
                .post(createOrder());
    }
}