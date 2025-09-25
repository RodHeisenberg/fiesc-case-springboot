package br.com.professorrodrigo.fiesccase.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoryDTO(
        Long id,
        @NotBlank(message = "Nome da categoria é obrigatório")
        String name,
        String description
) {}
