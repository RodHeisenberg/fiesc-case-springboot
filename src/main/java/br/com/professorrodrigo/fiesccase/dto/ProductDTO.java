package br.com.professorrodrigo.fiesccase.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.Instant;

public record ProductDTO(
        Long id,
        @NotBlank(message = "Nome do produto é obrigatório")
        String name,
        @Size(max = 255)
        String description,
        @NotNull
        @DecimalMin(value = "0.0", inclusive = false, message = "Preço deve ser maior que zero")
        @Digits(integer = 10, fraction = 2)
        BigDecimal price,
        Instant createdAt,
        @NotNull
        Long categoryId
) {}
