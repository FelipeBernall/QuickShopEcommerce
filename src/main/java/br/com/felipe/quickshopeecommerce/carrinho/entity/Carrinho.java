package br.com.felipe.quickshopeecommerce.carrinho.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "carrinhos")
public class Carrinho {

    @Id
    private String id;

    private List<ItemCarrinho> itens = new ArrayList<>();

    public Carrinho() {
    }

    public String getId() {
        return id;
    }

    public List<ItemCarrinho> getItens() {
        return itens;
    }

    public void setItens(List<ItemCarrinho> itens) {
        this.itens = itens;
    }
}