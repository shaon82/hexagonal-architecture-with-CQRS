package com.shaon.hexagonal.application.command;

import java.math.BigDecimal;

public record UpdateProductCommand (
        Long productId,
        String name,
        BigDecimal price) {
}
