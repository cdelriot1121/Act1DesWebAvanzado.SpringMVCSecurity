package com.example.DesarrolloWebAct1.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {


    /**
     * Configuraci\u00f3n de seguridad de los endpoints
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Desactivar CSRF para simplificar las pruebas en Postman
            .authorizeHttpRequests(auth -> auth
                // Endpoints SIN autenticaci\u00f3n
                .requestMatchers("/api/usuarios").permitAll()  // GET todos los usuarios
                .requestMatchers("/api/params").permitAll()     // GET params
                // Endpoints CON autenticaci\u00f3n
                .anyRequest().authenticated()                   // Resto requiere autenticaci\u00f3n
            )
            .httpBasic(httpBasic -> {}); // Autenticaci\u00f3n HTTP Basic

        return http.build();
    }

    /**
     * Bean para codificar contrase\u00f1as
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
