package com.Log.gestaoacesso.service;

import com.Log.gestaoacesso.domain.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.beans.factory.annotation.Value; // Importe o @Value do Spring
import org.springframework.stereotype.Service; // Importe o @Service do Spring

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service // Marca esta classe como um Serviço (Componente) do Spring
public class TokenService {

    // Esta anotação injeta o valor da nossa chave secreta do application.properties
    @Value("${api.security.token.secret}")
    private String secret;
    
    private static final String ISSUER = "API GestaoAcesso"; // O "emissor" do token

    /**
     * Gera um novo token JWT para o usuário fornecido.
     */
    public String gerarToken(Usuario usuario) {
        try {
            // Define o algoritmo de assinatura usando nossa chave secreta
            Algorithm algoritmo = Algorithm.HMAC256(secret);
            
            return JWT.create()
                    .withIssuer(ISSUER) // Define o emissor
                    .withSubject(usuario.getEmail()) // Define o "dono" do token (o e-mail dele)
                    .withExpiresAt(dataExpiracao()) // Define a data de validade
                    .sign(algoritmo); // Assina o token
                    
        } catch (JWTCreationException exception) {
            throw new RuntimeException("Erro ao gerar token JWT", exception);
        }
    }

    /**
     * Valida um token JWT e retorna o e-mail (subject) se o token for válido.
     */
    public String validarToken(String tokenJWT) {
        try {
            Algorithm algoritmo = Algorithm.HMAC256(secret);
            
            return JWT.require(algoritmo) // Prepara a verificação
                    .withIssuer(ISSUER) // Verifica se o emissor bate
                    .build()
                    .verify(tokenJWT) // Tenta verificar o token
                    .getSubject(); // Se der certo, retorna o e-mail (subject)
                    
        } catch (JWTVerificationException exception) {
            // Se o token for inválido, expirado ou a assinatura não bater, retorna vazio
            return ""; 
        }
    }

    // Método privado para calcular a data de expiração (2 horas à frente)
    private Instant dataExpiracao() {
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));
    }
}