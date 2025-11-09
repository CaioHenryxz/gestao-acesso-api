package com.Log.gestaoacesso.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.List;

@Entity // Diz ao JPA que esta classe é uma tabela
@Table(name = "usuarios") // Nome da tabela no MySQL
@Data // Lombok: @Getter, @Setter, @ToString, @EqualsAndHashCode
@NoArgsConstructor // Lombok: construtor vazio
@AllArgsConstructor // Lombok: construtor com todos os campos
@EqualsAndHashCode(of = "id")
public class Usuario implements UserDetails { // Implementa a interface do Spring Security

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String senha;

    @Enumerated(EnumType.STRING) // Salva o nome do cargo (ex: "CLIENTE") no banco
    @Column(nullable = false)
    private Cargo cargo;

    // --- MÉTODOS OBRIGATÓRIOS DO SPRING SECURITY (UserDetails) ---

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // A "permissão" do usuário é o seu cargo
        return List.of(new SimpleGrantedAuthority(this.cargo.name()));
    }

    @Override
    public String getPassword() {
        return this.senha;
    }

    @Override
    public String getUsername() {
        // Nosso sistema usa e-mail como username
        return this.email;
    }

    // Para este projeto, vamos manter tudo como 'true'
    @Override
    public boolean isAccountNonExpired() { return true; }
    @Override
    public boolean isAccountNonLocked() { return true; }
    @Override
    public boolean isCredentialsNonExpired() { return true; }
    @Override
    public boolean isEnabled() { return true; }
}