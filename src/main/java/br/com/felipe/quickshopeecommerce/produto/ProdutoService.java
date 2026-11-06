package br.com.felipe.quickshopeecommerce.produto;

import br.com.felipe.quickshopeecommerce.integration.fakestore.FakeStoreClient;
import br.com.felipe.quickshopeecommerce.integration.fakestore.response.ProdutoExternoResponse;
import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProdutoService {

    private final FakeStoreClient fakeStoreClient;

    public ProdutoService(FakeStoreClient fakeStoreClient) {
        this.fakeStoreClient = fakeStoreClient;
    }

    public ProdutoExternoResponse buscarPorId(Long id) {

        if (id <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "ID do produto invalido"
            );
        }

        try {
            ProdutoExternoResponse produto = fakeStoreClient.buscarPorId(id);

            if (produto == null) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Produto nao encontrado"
                );
            }

            return produto;

        } catch (FeignException.NotFound ex) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Produto nao encontrado",
                    ex
            );
        }
    }

    public List<ProdutoExternoResponse> buscarTodos() {
        return fakeStoreClient.buscarTodos();
    }
}