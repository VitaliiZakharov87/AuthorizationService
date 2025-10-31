package ru.netology.AuthorizationService.repository;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.Optional;


public class UserRepository {
    @AllArgsConstructor
    @Data
    private static class User {
        private String username;
        private String password;
        private List<Authorities> authorities;

        public String getUsername() {
            return username;
        }

        public String getPassword() {
            return password;
        }

        public List<Authorities> getAuthorities() {
            return authorities;
        }

        public User (String username, String password, List<Authorities> authorities) {
            this.username = username;
            this.password = password;
            this.authorities = authorities;
        }
    }

    private static final List<User> users = List.of(
            new User("Vitalii", "IgristoePass", List.of(Authorities.READ, Authorities.WRITE, Authorities.DELETE)),
            new User("Anastasiya", "DubaPass", List.of(Authorities.READ, Authorities.WRITE)
            ));

    public List<Authorities> getUserAuthorities(String user, String password) {
        Optional<User> lookupUser = users.stream()
                .filter(u -> u.getUsername().equals(user) && u.getPassword().equals(password))
                .findFirst();
        return lookupUser.isPresent() ? lookupUser.get().getAuthorities() : List.of();
    }

}