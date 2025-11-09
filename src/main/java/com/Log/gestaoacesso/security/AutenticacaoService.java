package com.Log.gestaoacesso.security;

import com.Log.gestaoacesso.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service // Marca como um Serviço do Spring
public class AutenticacaoService implements UserDetailsService {

    @Autowired // Injeta o repositório que criamos
    private UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // O Spring Security chama este método durante o login,
        // passando o e-mail (que chamamos de 'username')
        
        // Buscamos o usuário no banco pelo e-mail
        return usuarioRepository.findByEmail(email)
                // Se não encontrar, lança uma exceção
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + email));
    }
}