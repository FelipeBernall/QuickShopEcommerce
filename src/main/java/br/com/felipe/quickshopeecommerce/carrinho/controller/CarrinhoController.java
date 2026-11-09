package br.com.felipe.quickshopeecommerce.carrinho.controller;

import br.com.felipe.quickshopeecommerce.carrinho.controller.request.AdicionarItemRequest;
import br.com.felipe.quickshopeecommerce.carrinho.controller.request.AtualizarQuantidadeRequest;
import br.com.felipe.quickshopeecommerce.carrinho.entity.Carrinho;
import br.com.felipe.quickshopeecommerce.carrinho.service.CarrinhoService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carrinhos")
public class CarrinhoController {

    private final CarrinhoService service;

    public CarrinhoController(CarrinhoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Carrinho criar() {
        return service.criar();
    }

    @GetMapping("/{id}")
    public Carrinho buscarPorId(@PathVariable String id) {
        return service.buscarPorId(id);
    }

    @PostMapping("/{id}/itens")
    public Carrinho adicionarItem(
            @PathVariable String id,
            @RequestBody AdicionarItemRequest request
    ) {
        return service.adicionarItem(id, request);
    }

    @PatchMapping("/{id}/itens/{produtoId}")
    public Carrinho atualizarQuantidade(
            @PathVariable String id,
            @PathVariable Long produtoId,
            @RequestBody AtualizarQuantidadeRequest request
    ) {
        return service.atualizarQuantidade(
                id, produtoId, request
        );
    }

    @DeleteMapping("/{id}/itens/{produtoId}")
    public Carrinho removerItem(
            @PathVariable String id,
            @PathVariable Long produtoId
    ) {
        return service.removerItem(id, produtoId);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable String id) {
        service.excluir(id);
    }
}