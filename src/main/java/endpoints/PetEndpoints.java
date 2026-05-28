package endpoints;

public class PetEndpoints {
    public static final String PET_ENDPOINT = "/pet";
    public static final String FIND_BY_STATUS = "/findByStatus";
    public static final String FIND_BY_TAGS = "/findByTags";

    public static String petById(int id) {
        return PET_ENDPOINT + "/" + id;
    }
}