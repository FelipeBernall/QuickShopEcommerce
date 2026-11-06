package br.com.felipe.quickshopeecommerce.carrinho.service;

import br.com.felipe.quickshopeecommerce.carrinho.entity.Carrinho;
import br.com.felipe.quickshopeecommerce.carrinho.repository.CarrinhoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CarrinhoService {

    private final CarrinhoRepository repository;

    public CarrinhoService(CarrinhoRepository repository) {
        this.repository = repository;
    }

    public Carrinho criar() {
        Carrinho carrinho = new Carrinho();
        return repository.save(carrinho);
    }

    public Carrinho buscarPorId(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Carrinho nao encontrado"
                ));
    }
}