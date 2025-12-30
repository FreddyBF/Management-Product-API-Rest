package com.github.freddy.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record RequestProductDTO(
        @NotBlank(message = "O nome é obrigatorio")
        @Min(5)
        String name,
        @NotBlank(message = "Deve informar a categoria do producto")
        String category,
        @NotNull(message = "Deve fornecer o preço do producto")
        @Positive(message = "Preço inválido")
        BigDecimal price
) {
}
