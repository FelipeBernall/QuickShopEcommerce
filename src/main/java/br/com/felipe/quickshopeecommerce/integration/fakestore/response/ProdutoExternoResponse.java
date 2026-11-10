package br.com.felipe.quickshopeecommerce.integration.fakestore.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.math.BigDecimal;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ProdutoExternoResponse(
    Long id,
    String title,
    BigDecimal price,
    String description,
    String category,
    String image
) implements Serializable {
}
