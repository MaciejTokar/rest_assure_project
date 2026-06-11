package builder;

import pojo.User;

public class UserFactory {

    public static User createUser(Long id, String username, String firstName, String lastName, String email, String password, String phone, Integer userStatus) {
        return User.builder()
                .id(id)
                .username(username)
                .firstName(firstName)
                .lastName(lastName)
                .email(email)
                .password(password)
                .phone(phone)
                .userStatus(userStatus)
                .build();
    }

    public static User defaultUser() {
        return User.builder()
                .id(3L)
                .username("testabc321")
                .firstName("Adam")
                .lastName("Kowalski")
                .email("kowalski@gmail.com")
                .password("test")
                .phone("123456789")
                .userStatus(0)
                .build();
    }
}