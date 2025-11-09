package com.Log.gestaoacesso.controller;

// Importa todas as classes que vamos usar
import com.Log.gestaoacesso.domain.Usuario;
import com.Log.gestaoacesso.dto.DadosCadastroDTO;
import com.Log.gestaoacesso.dto.DadosLoginDTO;
import com.Log.gestaoacesso.dto.TokenResponseDTO;
import com.Log.gestaoacesso.repository.UsuarioRepository;
import com.Log.gestaoacesso.service.TokenService;
import jakarta.validation.Valid; // Para validar o @RequestBody
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // Marca como um controlador de API REST
@RequestMapping("/auth") // Todas as rotas nesta classe começarão com "/auth"
public class AutenticacaoController {

    // Injeta todas as ferramentas que precisamos
    @Autowired
    private AuthenticationManager manager;
    @Autowired
    private TokenService tokenService;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Endpoint para fazer login (público)
     */
    @PostMapping("/login")
    public ResponseEntity<TokenResponseDTO> login(@RequestBody @Valid DadosLoginDTO dados) {
        // 1. Cria um token de autenticação com o e-mail e senha
        var authToken = new UsernamePasswordAuthenticationToken(dados.email(), dados.senha());
        
        // 2. O manager vai usar o AutenticacaoService para validar o usuário e senha
        var authentication = manager.authenticate(authToken);
        
        // 3. Se tudo deu certo, pega o usuário autenticado
        var usuario = (Usuario) authentication.getPrincipal();
        
        // 4. Gera um token JWT para esse usuário
        String tokenJWT = tokenService.gerarToken(usuario);
        
        // 5. Retorna o token para o frontend
        return ResponseEntity.ok(new TokenResponseDTO(tokenJWT));
    }

    /**
     * Endpoint para registrar novos usuários (só para ADMINs)
     */
    @PostMapping("/registrar")
    public ResponseEntity<String> registrar(@RequestBody @Valid DadosCadastroDTO dados) {
        // Lembre-se: O SecurityConfig já protegeu esta rota.
        // Se um usuário não-admin tentar chamar, ele receberá "403 Forbidden"
        // antes mesmo de entrar neste método.
        
        // 1. Verifica se o e-mail já existe no banco
        if (usuarioRepository.findByEmail(dados.email()).isPresent()) {
            return ResponseEntity.badRequest().body("E-mail já cadastrado.");
        }
        
        // 2. Cria a nova entidade Usuario
        Usuario novoUsuario = new Usuario();
        novoUsuario.setEmail(dados.email());
        novoUsuario.setSenha(passwordEncoder.encode(dados.senha())); // CRIPTOGRAFA A SENHA
        novoUsuario.setCargo(dados.cargo()); // Define a posição
        
        // 3. Salva o novo usuário no banco
        usuarioRepository.save(novoUsuario);
        
        return ResponseEntity.ok("Usuário cadastrado com sucesso.");
    }
}