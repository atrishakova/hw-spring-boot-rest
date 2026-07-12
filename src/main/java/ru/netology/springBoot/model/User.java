package ru.netology.springBoot.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class User {

    @NotBlank(message = "User name cannot be empty")
    @Size(min = 2, max = 50, message = "User name must be between 2 and 50 characters")
    private String user;

    @NotBlank(message = "Password cannot be empty")
    @Size(min = 3, max = 100, message = "Password must be between 3 and 100 characters")
    private String password;

    // Конструкторы
    public User() {
    }

    public User(String user, String password) {
        this.user = user;
        this.password = password;
    }

    // Геттеры и сеттеры
    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "User{user='" + user + "', password='[PROTECTED]'}";
    }
}