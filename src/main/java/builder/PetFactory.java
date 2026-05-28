package builder;

import pojo.Category;
import pojo.Pet;
import pojo.Tags;
import pojo.enums.Status;

import java.util.Arrays;
import java.util.List;

public class PetFactory {

    public static Pet createPet(Long id, Long categoryId, String categoryName, String name, List<String> photoUrls, List<Tags> tags, Status status) {
        return Pet.builder()
                .id(id)
                .category(new Category(categoryId, categoryName))
                .name(name)
                .photoUrls(photoUrls)
                .tags(tags)
                .status(status)
                .build();
    }

    public static Pet defaultPet() {
        return Pet.builder()
                .id(2L)
                .category(new Category(0L, "put_string"))
                .name("put_dog")
                .photoUrls(Arrays.asList("photo_url"))
                .tags(Arrays.asList(new Tags(2L, "string_tags")))
                .status(Status.AVAILABLE)
                .build();
    }
}
