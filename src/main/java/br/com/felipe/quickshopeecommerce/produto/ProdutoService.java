package br.com.felipe.quickshopeecommerce.produto;

import br.com.felipe.quickshopeecommerce.integration.fakestore.FakeStoreClient;
import br.com.felipe.quickshopeecommerce.integration.fakestore.response.ProdutoExternoResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final FakeStoreClient fakeStoreClient;

    public ProdutoService(FakeStoreClient fakeStoreClient) {
        this.fakeStoreClient = fakeStoreClient;
    }

    public ProdutoExternoResponse buscarPorId(Long id) {
        return fakeStoreClient.buscarPorId(id);
    }

    public List<ProdutoExternoResponse> buscarTodos() {
        return fakeStoreClient.buscarTodos();
    }
}