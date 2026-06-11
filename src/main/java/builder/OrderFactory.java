package builder;

import pojo.Order;

public class OrderFactory {

    public static Order createOrder(Long id, Long petId, Integer quantity, String shipDate, String status, String complete) {
        return Order.builder()
                .id(id)
                .petId(petId)
                .quantity(quantity)
                .shipDate(shipDate)
                .status(status)
                .complete(complete)
                .build();
    }

    public static Order defaultOrder() {
        return Order.builder()
                .id(5L)
                .petId(0L)
                .quantity(1)
                .shipDate("2023-05-12T16:17:27.602Z")
                .status("placed")
                .complete("true")
                .build();
    }
}