import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

public class RestAssureTest {

    private final static String ENDPOINT = "https://petstore.swagger.io/v2";

    @Test
    void test() {
        Response response = RestAssured.given()
                .baseUri(ENDPOINT)
                .when()
                .get("/pet/10")
                .then()
                .statusCode(200)
                .extract().response();
    }
}
