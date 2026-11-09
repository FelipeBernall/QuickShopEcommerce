package br.com.felipe.quickshopeecommerce.carrinho.controller.request;

public record AdicionarItemRequest(
        Long produtoId,
        Integer quantidade
) {
}