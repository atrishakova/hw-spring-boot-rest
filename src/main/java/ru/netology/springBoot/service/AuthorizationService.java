package ru.netology.springBoot.service;

import org.springframework.stereotype.Service;
import ru.netology.springBoot.enums.Authorities;
import ru.netology.springBoot.exceptions.InvalidCredentials;
import ru.netology.springBoot.exceptions.UnauthorizedUser;
import ru.netology.springBoot.model.User;
import ru.netology.springBoot.repository.UserRepository;

import java.util.List;

@Service
public class AuthorizationService {
    UserRepository userRepository;

    public AuthorizationService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<Authorities> getAuthorities(User user) {
        if (user == null) {
            throw new InvalidCredentials("User object is null");
        }

        String username = user.getUser();
        String password = user.getPassword();

        if (isEmpty(username) || isEmpty(password)) {
            throw new InvalidCredentials("User name or password is empty");
        }

        List<Authorities> userAuthorities = userRepository.getUserAuthorities(username, password);
        if (isEmpty(userAuthorities)) {
            throw new UnauthorizedUser("Unknown user " + user);
        }
        return userAuthorities;
    }

    private boolean isEmpty(String str) {
        return str == null || str.isEmpty();
    }

    private boolean isEmpty(List<?> str) {
        return str == null || str.isEmpty();
    }
}
