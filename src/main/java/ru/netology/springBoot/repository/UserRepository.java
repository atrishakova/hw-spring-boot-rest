package ru.netology.springBoot.repository;

import org.springframework.stereotype.Repository;
import ru.netology.springBoot.enums.Authorities;

import java.util.*;

@Repository
public class UserRepository {
    private final Map<String, UserCredentials> users = new HashMap<>();

    public UserRepository() {
        // Тестовые данные
        users.put("admin", new UserCredentials("admin123", Arrays.asList(Authorities.READ, Authorities.WRITE, Authorities.DELETE)));
        users.put("user", new UserCredentials("user123", List.of(Authorities.READ)));
        users.put("guest", new UserCredentials("guest123", Collections.emptyList()));
    }

    public List<Authorities> getUserAuthorities(String user, String password) {
       UserCredentials userCredentials = users.get(user);

        if (userCredentials == null || !userCredentials.password.equals(password)) {
            return Collections.emptyList();
        }

        return userCredentials.authorities;
    }

    private static class UserCredentials {
        private final String password;
        private final List<Authorities> authorities;


        private UserCredentials(String password, List<Authorities> authorities) {
            this.password = password;
            this.authorities = authorities;
        }
    }
}
