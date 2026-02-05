package com.entrevista.api.product.controller.dto;

import java.math.BigDecimal;

public record ProductResponseDto(
        Long id,
        String name,
        String description,
        Integer quantity,
        BigDecimal price
) {}