package endpoints;

public class UserEndpoints {

    public static final String USER_ENDPOINT = "/user";
    public static final String CREATE_WITH_ARRAY = "/createWithArray";
    public static final String CREATE_WITH_LIST = "/createWithList";
    public static final String USER_LOGIN = "/login";
    public static final String USER_LOGOUT = "/logout";

    public static String userByUsername(String username) {
        return USER_ENDPOINT + "/" + username;
    }

    public static String userLogin() {
        return USER_ENDPOINT + USER_LOGIN;
    }

    public static String userLogout() {
        return USER_ENDPOINT + USER_LOGOUT;
    }

    public static String userWithList() {
        return USER_ENDPOINT + CREATE_WITH_LIST;
    }

    public static String userWithArray() {
        return USER_ENDPOINT + CREATE_WITH_ARRAY;
    }
}