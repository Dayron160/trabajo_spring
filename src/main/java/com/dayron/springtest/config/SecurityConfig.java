package com.dayron.springtest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.GET, Config.API_URL + "/**").hasAnyRole("STANDARD", "ADMIN")
                        .requestMatchers(HttpMethod.PUT, Config.API_URL + "/**").hasAnyRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, Config.API_URL + "/frases/*/valoraciones").hasAnyRole("STANDARD", "ADMIN")
                        .requestMatchers(HttpMethod.POST, Config.API_URL + "/**").hasAnyRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, Config.API_URL + "/**").hasRole("ADMIN")
                         .requestMatchers(HttpMethod.GET, Config.API_URL + "/swagger-ui/**").permitAll()
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults()); 
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); 
    }
}