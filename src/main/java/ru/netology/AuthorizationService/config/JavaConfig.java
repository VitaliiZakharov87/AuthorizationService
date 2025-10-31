package ru.netology.AuthorizationService.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.netology.AuthorizationService.controller.AuthorizationController;
import ru.netology.AuthorizationService.repository.UserRepository;
import ru.netology.AuthorizationService.service.AuthorizationService;

@Configuration
public class JavaConfig {

    @Bean
    public UserRepository userRepository() {
        return new UserRepository();
    }

    @Bean
    public AuthorizationService authorizationService() {
        return new AuthorizationService();
    }

    @Bean
    public AuthorizationController authorizationController() {
        return new AuthorizationController();
    }
}
