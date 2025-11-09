package com.Log.gestaoacesso.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// Usamos 'record' (do Java moderno) que é perfeito para DTOs.
// Ele automaticamente cria construtores, getters e hashCode/equals.
public record DadosLoginDTO(
        @NotBlank @Email String email,
        @NotBlank String senha) {
}