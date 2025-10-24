package com.exercise.springpractice;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity

public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // 포스트맨/개발 단계에서만 임시 비활성화
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.POST, "/api/users/signup").permitAll()
                        // 회원가입(POST)
                        .requestMatchers(HttpMethod.GET, "/api/users/{id}").permitAll()
                        // 단일 회원 조회(GET)
                        .anyRequest().permitAll() // 데모 중엔 열어두고, 추후 authenticated()로 변경
                );
        return http.build();
    }
}
