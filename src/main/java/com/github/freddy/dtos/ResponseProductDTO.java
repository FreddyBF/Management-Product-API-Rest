package com.github.freddy.dtos;

import java.math.BigDecimal;
import java.util.UUID;

public record ResponseProductDTO(
        UUID idProduct,
        String name,
        String category,
        BigDecimal price
) {
}
