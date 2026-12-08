package com.inmobiliaria.inmobiliaria.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // Se encriptan las contraseñas con BCrypt
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Permisos de cada rol
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // Paginas que puede ver cualquier persona
                        .requestMatchers("/", "/propiedades", "/propiedades/*", "/nosotros",
                                "/contacto", "/registro", "/login", "/css/**", "/img/**", "/error").permitAll()
                        // Solo los cliente
                        .requestMatchers("/mis-consultas/**", "/propiedades/*/consultar").hasRole("CLIENTE")
                        // El agente y el admin
                        .requestMatchers("/gestion/**").hasAnyRole("AGENTE", "ADMIN")
                        // Solo admin
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                         // Para lo demas hay que iniciar sesion
                        .anyRequest().authenticated()
                )
                // Usa nuestra pantalla de login en vez de la de Spring
                .formLogin(form -> form.loginPage("/login").permitAll())
                .logout(logout -> logout.logoutSuccessUrl("/").permitAll());

        return http.build();
    }
}