package com.Log.gestaoacesso.security;

import com.Log.gestaoacesso.repository.UsuarioRepository;
import com.Log.gestaoacesso.service.TokenService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component // Marca como um Componente genérico do Spring
public class SecurityFilter extends OncePerRequestFilter { // Garante que o filtro rode só uma vez por requisição

    @Autowired
    private TokenService tokenService; // Nosso serviço de token
    @Autowired
    private UsuarioRepository usuarioRepository; // Nosso repositório

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // Pega o token do cabeçalho "Authorization"
        String tokenJWT = recuperarToken(request);

        if (tokenJWT != null) {
            // Se veio um token, valida
            String email = tokenService.validarToken(tokenJWT);
            
            // Busca o usuário no banco pelo e-mail extraído do token
            UserDetails usuario = usuarioRepository.findByEmail(email).orElse(null);

            if (usuario != null) {
                // Se o usuário existe e o token é válido,
                // nós o "colocamos" no contexto do Spring Security
                var authentication = new UsernamePasswordAuthenticationToken(usuario, null, usuario.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }
        
        // Continua para o próximo filtro ou para o controlador
        filterChain.doFilter(request, response);
    }

    private String recuperarToken(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null) {
            return null;
        }
        // O token vem no formato "Bearer <token...>", removemos o "Bearer "
        return authHeader.replace("Bearer ", "");
    }
}