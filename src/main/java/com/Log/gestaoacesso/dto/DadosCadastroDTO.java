package com.Log.gestaoacesso.dto;

import com.Log.gestaoacesso.domain.Cargo; // Importa nosso Enum
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosCadastroDTO(
        @NotBlank @Email String email,
        @NotBlank String senha,
        @NotNull Cargo cargo) { // O cargo (posição) é definido no cadastro
}