package tests;

import org.junit.jupiter.api.Tag;
import pojo.Pet;
import pojo.Tags;
import pojo.Category;
import pojo.ResponseCode;
import org.junit.jupiter.api.Assertions;

import java.util.List;
import java.util.Arrays;

import client.PetClient;
import pojo.enums.Status;
import org.junit.jupiter.api.Test;
import io.restassured.response.Response;

import static builder.PetFactory.createPet;
import static builder.PetFactory.defaultPet;

public class PetTest {

    private final PetClient petClient;

    public PetTest() {
        petClient = new PetClient();
    }

    @Test
    void getPet() {
        Response response = petClient.getPet(2)
                .then()
                .statusCode(200)
                .extract().response();

        Assertions.assertEquals(2, response.jsonPath().getInt("id"));
        Assertions.assertEquals("sold", response.jsonPath().getString("status"));
    }

    @Test
    void getPetById() {
        Response response = petClient.getPetById(2)
                .then()
                .statusCode(200)
                .extract().response();

        Assertions.assertEquals(2, response.jsonPath().getInt("id"));
        Assertions.assertEquals("sold", response.jsonPath().getString("status"));
    }

    @Test
    void getPetByStatus() {
        Response response = petClient.getPetByStatus("available")
                .then()
                .statusCode(500)
                .extract().response();

        Assertions.assertEquals(500, response.statusCode());
    }

    @Test
    void getPetByStatusV2() {
        Pet[] availables = petClient.getPetByStatusV2("available")
                .then()
                .statusCode(200)
                .extract().as(Pet[].class);

        List<Pet> list = Arrays.asList(availables);

        Assertions.assertNotNull(list);

        for (Pet pet : list) {
            Assertions.assertNotNull(pet.getId());
        }

        Assertions.assertTrue(list.stream()
                .anyMatch(p -> p.getId().equals(2L)
                        && p.getPhotoUrls().getFirst().equals("photo_url")
                        && p.getTags().getFirst().getName().equals("string_tags")
                        && p.getStatus().getValue().equals(Status.AVAILABLE.getValue())));

        for (Pet pet : list) {
            if (pet.getId().equals(2L)) {
                Assertions.assertEquals("object_dog", pet.getName());
                Assertions.assertEquals("photo_url", pet.getPhotoUrls().getFirst());
                Assertions.assertEquals(0, pet.getCategory().getId());
                Assertions.assertEquals("category_string", pet.getCategory().getName());
                Assertions.assertEquals(Status.AVAILABLE.getValue(), pet.getStatus().getValue());
                Assertions.assertEquals(0, pet.getTags().getFirst().getId());
                Assertions.assertEquals("string_tags", pet.getTags().getFirst().getName());
            }
        }

        for (Pet pet : list) {
            if (pet.getId().equals(2L)) {
                List<String> pies = pet.getPhotoUrls().stream()
                        .filter(o -> o.trim().equalsIgnoreCase("pies"))
                        .toList();
                System.out.println(pies);
            }
        }

        for (Pet pet : list) {
            if (pet.getId().equals(2L)) {
                long pies = pet.getPhotoUrls().stream()
                        .filter(o -> o.trim().equalsIgnoreCase("pies"))
                        .count();
                System.out.println(pies);
            }
        }
    }

    @Test
    void getPetByTags() {
        Response response = petClient.getPetByTags(new Tags(0L, "fill some value"))
                .then()
                .statusCode(500)
                .extract().response();

        Assertions.assertEquals(500, response.statusCode());
    }

    @Test
    void postPet() {
        Pet pet = petClient.postPet(createPet(2L, 0L, "category_string", "object_dog",
                Arrays.asList("photo_url", "kot", "pies", "pies", " pies ", "PIES", "ptak"), Arrays.asList(new Tags(2L, "string_tags")), Status.AVAILABLE))
                .then()
                .statusCode(200)
                .extract().as(Pet.class);

        Assertions.assertFalse(pet.getCategory().getId().equals(1), "ID is the same but shouldn't");
        Assertions.assertTrue(pet.getTags().stream()
                .anyMatch(s -> s.getName().equals("object_dog") && s.getId().equals(2)));
    }

    @Test
    void postPet2() {
        Pet pet = petClient.postPet(defaultPet().toBuilder().category(Category.builder().id(2L).build()).tags(List.of(Tags.builder().name("object_dog").id(2L).build())).build())
                .then()
                .statusCode(200)
                .extract().as(Pet.class);

        Assertions.assertFalse(pet.getCategory().getId().equals(1L), "ID is the same but shouldn't");
        Assertions.assertTrue(pet.getTags().stream()
                .anyMatch(s -> s.getName().equals("object_dog") && s.getId().equals(2L)));
    }

    @Test
    void postPetByJson() {
        String pet = """
                {
                  "id": 2,
                  "category": {
                    "id": 0,
                    "name": "string"
                  },
                  "name": "pies",
                  "photoUrls": [
                    "string"
                  ],
                  "tags": [
                    {
                      "id": 0,
                      "name": "bla"
                    },
                    {
                      "id": 1,
                      "name": "bla"
                    }
                  ],
                  "status": "available"
                }
                """;

        Pet pet1 = petClient.postPet(pet)
                .then()
                .statusCode(200)
                .extract().as(Pet.class);

        Assertions.assertFalse(pet1.getCategory().getId().equals(1), "ID is the same but shouldn't");

        Assertions.assertTrue(pet1.getTags().stream()
                .anyMatch(s -> s.getName().equals("bla") && s.getId().equals(1)));
    }

    @Test
    void deletePet() {
        ResponseCode responseCode = petClient.deletePet(2)
                .then()
                .statusCode(200)
                .extract().as(ResponseCode.class);

        Assertions.assertEquals(200, responseCode.getCode());
    }

    @Test
    void putPet() {
        Pet pet = Pet.builder()
                .id(2L)
                .category(new Category(0L, "put_string"))
                .name("put_dog")
                .photoUrls(Arrays.asList("photo_url"))
                .tags(Arrays.asList(new Tags(0L, "string_tags")))
                .status(Status.AVAILABLE)
                .build();

        petClient.putPet(pet)
                .then()
                .statusCode(200);
//        TODO
//        dodać te same mechanizmy do user i store z petstore v2
//        komunikacja asynchroniczna - ogarnąć, w AWS z SQS - na czym polega, jakie są kody odpowiedzi (stosowanie, w jakiej sytuacji), w jaki sposób requesty są przekazywane
//        poczytać o kafka
    }
}