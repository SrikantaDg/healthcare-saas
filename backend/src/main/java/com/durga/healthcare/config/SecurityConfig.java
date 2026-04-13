package com.durga.healthcare.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @SuppressWarnings("removal")
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()  // disable CSRF for APIs (important for Postman/REST clients)
            .authorizeHttpRequests()
            .requestMatchers("/doctors/**", "/patients/**", "/appointment/**").permitAll() // allow without login
            .anyRequest().authenticated()
            .and()
            .httpBasic(); // use Basic Auth with user/password

        return http.build();
    }
}
