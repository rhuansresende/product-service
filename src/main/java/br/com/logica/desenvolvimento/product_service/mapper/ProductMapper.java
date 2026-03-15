package br.com.logica.desenvolvimento.product_service.mapper;

import br.com.logica.desenvolvimento.product_service.dto.ProductRequest;
import br.com.logica.desenvolvimento.product_service.dto.ProductResponse;
import br.com.logica.desenvolvimento.product_service.model.Product;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    private final ObjectMapper objectMapper;

    public ProductMapper(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public ProductResponse toResponse(Product product) {
        ProductResponse produtoResponse = new ProductResponse();
        produtoResponse.setId(product.getId());
        produtoResponse.setName(product.getName().toUpperCase());
        produtoResponse.setCode(product.getCode());
        produtoResponse.setCurrentQuantity(product.getCurrentQuantity());
        produtoResponse.setMinimumQuantity(product.getMinimumQuantity());
        produtoResponse.setPrice(product.getPrice());
        produtoResponse.setSalePrice(product.getSalePrice());
        produtoResponse.setPercentageProfit(product.getPercentageProfit());
        produtoResponse.setStatus(product.getStatus());
        return produtoResponse;
    }

    public Product toEntity(ProductRequest productRequest) {
        return new Product(
                productRequest.getName().trim().toUpperCase(),
                productRequest.getCode(),
                productRequest.getCurrentQuantity(),
                productRequest.getMinimumQuantity(),
                productRequest.getPrice(),
                productRequest.getPercentageProfit()
        );
    }

    public String toJson(Product product) throws JsonProcessingException {
        return this.objectMapper.writeValueAsString(product);
    }
}
