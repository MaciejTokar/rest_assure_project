package tests;

import pojo.Order;
import client.StoreClient;
import org.junit.jupiter.api.Test;

import static builder.OrderFactory.createOrder;

public class StoreTest {

    private final StoreClient storeClient;

    public StoreTest() {
        storeClient = new StoreClient();
    }

    @Test
    void getInventory() {
        storeClient.getInventory()
                .then()
                .statusCode(200)
                .extract().response();
    }

    @Test
    void getOrder() {
        storeClient.getOrderById(5)
                .then()
                .statusCode(200)
                .extract().as(Order.class);
    }

    @Test
    void deleteOrder() {
        storeClient.deleteOrder(5)
                .then()
                .statusCode(200);
    }

    @Test
    void postOrder() {
        storeClient.postOrder(createOrder(5L, 0L, 1, "2023-05-12T16:17:27.602Z", "placed", "true"))
                .then()
                .statusCode(200)
                .extract().as(Order.class);
    }
}