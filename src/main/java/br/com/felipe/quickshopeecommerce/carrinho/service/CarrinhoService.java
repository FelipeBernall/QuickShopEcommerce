package br.com.felipe.quickshopeecommerce.carrinho.service;

import br.com.felipe.quickshopeecommerce.carrinho.controller.request.AdicionarItemRequest;
import br.com.felipe.quickshopeecommerce.carrinho.entity.Carrinho;
import br.com.felipe.quickshopeecommerce.carrinho.entity.ItemCarrinho;
import br.com.felipe.quickshopeecommerce.carrinho.repository.CarrinhoRepository;
import br.com.felipe.quickshopeecommerce.integration.fakestore.response.ProdutoExternoResponse;
import br.com.felipe.quickshopeecommerce.produto.ProdutoService;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarrinhoService {

    private final CarrinhoRepository repository;
    private final ProdutoService produtoService;

    public CarrinhoService(
            CarrinhoRepository repository,
            ProdutoService produtoService
    ) {
        this.repository = repository;
        this.produtoService = produtoService;
    }

    public Carrinho criar() {
        return repository.save(new Carrinho());
    }

    public Carrinho buscarPorId(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Carrinho nao encontrado"
                ));
    }

    public Carrinho adicionarItem(
            String carrinhoId,
            AdicionarItemRequest request
    ) {

        if (request == null
                || request.produtoId() == null
                || request.produtoId() <= 0
                || request.quantidade() == null
                || request.quantidade() <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Produto e quantidade devem ser validos"
            );
        }

        Carrinho carrinho = buscarPorId(carrinhoId);

        ProdutoExternoResponse produto =
                produtoService.buscarPorId(request.produtoId());

        List<ItemCarrinho> itens =
                new ArrayList<>(carrinho.getItens());

        boolean encontrado = false;

        for (int i = 0; i < itens.size(); i++) {

            ItemCarrinho item = itens.get(i);

            if (item.produtoId().equals(produto.id())) {

                long novaQuantidade =
                        (long) item.quantidade() + request.quantidade();

                if (novaQuantidade > Integer.MAX_VALUE) {
                    throw new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "Quantidade excede o limite permitido"
                    );
                }

                itens.set(i, new ItemCarrinho(
                        item.produtoId(),
                        item.titulo(),
                        item.precoUnitario(),
                        (int) novaQuantidade
                ));

                encontrado = true;
                break;
            }
        }

        if (!encontrado) {

            ItemCarrinho novoItem = new ItemCarrinho(
                    produto.id(),
                    produto.title(),
                    produto.price(),
                    request.quantidade()
            );

            itens.add(novoItem);
        }

        carrinho.setItens(itens);

        return repository.save(carrinho);
    }
}