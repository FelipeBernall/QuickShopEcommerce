package br.com.felipe.quickshopeecommerce.carrinho.repository;

import br.com.felipe.quickshopeecommerce.carrinho.entity.Carrinho;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CarrinhoRepository
        extends MongoRepository<Carrinho, String> {
}