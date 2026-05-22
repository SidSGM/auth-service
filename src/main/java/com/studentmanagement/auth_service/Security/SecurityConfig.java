package com.studentmanagement.auth_service.Security;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Disable CSRF protection so POST requests from Postman work
                .csrf(csrf -> csrf.disable())

                // Configure route authorization
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/saveUser").permitAll() // Allow everyone to access /saveUser
                        .anyRequest().authenticated()             // Require authentication for everything else
                );

        return http.build();
    }
}