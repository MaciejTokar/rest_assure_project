package endpoints;

public class StoreEndpoints {

    public static final String STORE_ENDPOINT = "/store";
    public static final String INVENTORY = "/inventory";
    public static final String CREATE_ORDER = "/order";

    public static String orderById(int id) {
        return STORE_ENDPOINT + CREATE_ORDER + "/" + id;
    }

    public static String inventory() {
        return STORE_ENDPOINT + INVENTORY;
    }

    public static String createOrder() {
        return STORE_ENDPOINT + CREATE_ORDER;
    }
}