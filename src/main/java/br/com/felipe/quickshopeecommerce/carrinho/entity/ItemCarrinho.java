package br.com.felipe.quickshopeecommerce.carrinho.entity;

import java.math.BigDecimal;

public record ItemCarrinho(
        Long produtoId,
        String titulo,
        BigDecimal precoUnitario,
        int quantidade
) {
}