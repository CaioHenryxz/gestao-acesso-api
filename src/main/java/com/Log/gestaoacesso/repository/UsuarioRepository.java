package com.Log.gestaoacesso.repository;

import com.Log.gestaoacesso.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// JpaRepository nos dá todos os métodos (save, findById, delete, etc.) de graça
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // O Spring Data JPA cria a query automaticamente só pelo nome do método
    Optional<Usuario> findByEmail(String email);
}