package com.Log.gestaoacesso.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy; // Importante
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration // Marca como uma classe de Configuração
@EnableWebSecurity // Habilita a segurança web do Spring
public class SecurityConfig {

    @Autowired
    private SecurityFilter securityFilter; // Nosso filtro

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable()) // <-- ESTA É A LINHA CRÍTICA
                
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(authz -> authz
                        // Libera o endpoint de login
                        .requestMatchers(HttpMethod.POST, "/auth/login").permitAll() 
                        
                        // Protege o endpoint de registro
                        .requestMatchers(HttpMethod.POST, "/auth/registrar").hasAuthority("ADMINISTRADOR") 
                        
                        // Protege rotas por cargo
                        .requestMatchers("/portaria/**").hasAnyAuthority("ADMINISTRADOR", "PORTARIA")
                        .requestMatchers("/cliente/**").hasAnyAuthority("ADMINISTRADOR", "CLIENTE")
                        .requestMatchers("/admin/**").hasAuthority("ADMINISTRADOR")
                        
                        // Todas as outras rotas devem ser autenticadas
                        .anyRequest().authenticated() 
                )
                .addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
    @Bean // Diz ao Spring como criptografar senhas
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean // Diz ao Spring como obter o gerenciador de autenticação
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}