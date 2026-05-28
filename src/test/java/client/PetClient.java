package client;

import pojo.Pet;
import pojo.Tags;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static endpoints.PetEndpoints.*;
import static client.BaseApiClient.getBaseRequestV2;
import static client.BaseApiClient.getBaseRequestV3;

public class PetClient {

    public Response getPet(int id) {
        return RestAssured.given()
                .spec(getBaseRequestV2())
                .when()
                .get(petById(id));
    }

    public Response getPetById(int id) {
        return RestAssured.given()
                .spec(getBaseRequestV3())
                .when()
                .get(petById(id));
    }

    public Response getPetByStatus(String status) {
        return RestAssured.given()
                .queryParam("status", status)
                .spec(getBaseRequestV3())
                .when()
                .get(PET_ENDPOINT + FIND_BY_STATUS);
    }

    public Response getPetByStatusV2(String status) {
        return RestAssured.given()
                .queryParam("status", status)
                .spec(getBaseRequestV2())
                .when()
                .get(PET_ENDPOINT + FIND_BY_STATUS);
    }

    public Response getPetByTags(Tags tags) {
        return RestAssured.given()
                .queryParam("tags", tags.getName())
                .spec(getBaseRequestV3())
                .when()
                .get(PET_ENDPOINT + FIND_BY_TAGS);
    }

    public Response postPet(Pet pet) {
        return RestAssured.given()
                .spec(getBaseRequestV2())
                .body(pet)
                .when()
                .post(PET_ENDPOINT);
    }

    public Response postPet(String pet) {
        return RestAssured.given()
                .spec(getBaseRequestV2())
                .body(pet)
                .when()
                .post(PET_ENDPOINT);
    }

    public Response deletePet(int id) {
        return RestAssured.given()
                .spec(getBaseRequestV2())
                .when()
                .delete(petById(id));
    }

    public Response putPet(Pet pet) {
        return RestAssured.given()
                .spec(getBaseRequestV2())
                .body(pet)
                .when()
                .put(PET_ENDPOINT);
    }
}