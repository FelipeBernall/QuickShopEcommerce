package br.com.felipe.quickshopeecommerce.integration.fakestore;

import br.com.felipe.quickshopeecommerce.integration.fakestore.response.ProdutoExternoResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(
        name = "fakeStoreClient",
        url = "${integration.fake-store.base-url}"
)
public interface FakeStoreClient {

    @GetMapping(value = "/products/{id}",
                produces = MediaType.APPLICATION_JSON_VALUE
    )
    ProdutoExternoResponse buscarPorId(
            @PathVariable("id") Long id
    );

    @GetMapping(value = "/products",
                produces = MediaType.APPLICATION_JSON_VALUE
    )
    List<ProdutoExternoResponse> buscarTodos();
}