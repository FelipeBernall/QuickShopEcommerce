package br.com.felipe.quickshopeecommerce.carrinho.controller;

import br.com.felipe.quickshopeecommerce.carrinho.controller.request.AdicionarItemRequest;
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

    @PostMapping("/{id}/itens")
    public Carrinho adicionarItem(
            @PathVariable String id,
            @RequestBody AdicionarItemRequest request
    ) {
        return service.adicionarItem(id, request);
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
}