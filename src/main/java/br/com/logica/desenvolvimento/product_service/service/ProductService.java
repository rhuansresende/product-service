package br.com.logica.desenvolvimento.product_service.service;

import br.com.logica.desenvolvimento.arq_core.exception.InfraException;
import br.com.logica.desenvolvimento.arq_core.exception.ValidationException;
import br.com.logica.desenvolvimento.product_service.dto.ProductRequest;
import br.com.logica.desenvolvimento.product_service.dto.ProductResponse;
import br.com.logica.desenvolvimento.product_service.mapper.ProductMapper;
import br.com.logica.desenvolvimento.product_service.model.Product;
import br.com.logica.desenvolvimento.product_service.model.ProductOutboxEvent;
import br.com.logica.desenvolvimento.product_service.model.Situacao;
import br.com.logica.desenvolvimento.product_service.repository.ProductOutboxEventRepository;
import br.com.logica.desenvolvimento.product_service.repository.ProductRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductMapper productMapper;
    private final ProductRepository productRepository;
    private final ProductOutboxEventRepository productOutboxEventRepository;

    public ProductService(ProductMapper productMapper, ProductRepository productRepository, ProductOutboxEventRepository productOutboxEventRepository) {
        this.productMapper = productMapper;
        this.productRepository = productRepository;
        this.productOutboxEventRepository = productOutboxEventRepository;
    }

    public ProductResponse save(@Valid ProductRequest productRequest) {

        try {
            var existingProduct = productRepository.findProdutoByNameAndStatus(
                    productRequest.getName().trim().toUpperCase(),
                    Situacao.ATIVO
            );

            if (existingProduct != null) {
                return productMapper.toResponse(existingProduct);
            }

            Product product = productMapper.toEntity(productRequest);
            product.setStatus(Situacao.ATIVO);
            productRepository.save(product);

            ProductOutboxEvent productOutboxEvent = new ProductOutboxEvent(
                    "Product",
                    product.getId(),
                    "product_created",
                    productMapper.toJson(product)
            );

            productOutboxEventRepository.save(productOutboxEvent);

            return productMapper.toResponse(product);

        } catch (JsonProcessingException e) {
            throw new InfraException(e);
        }
    }

    public Page<ProductResponse> findAll(String name, String status, Pageable pageable) {
        Page<Product> page = productRepository.filter(
                name,
                status != null && !status.isBlank() ? Situacao.valueOf(status.toUpperCase()) : Situacao.ATIVO,
                pageable);
        return page.map(productMapper::toResponse);
    }

    public List<ProductResponse> findAll() {
        return productRepository.findAll()
                .stream()
                .filter(product -> product.getStatus() == Situacao.ATIVO)
                .sorted((p1, p2) -> p1.getName().compareTo(p2.getName()))
                .map(productMapper::toResponse)
                .toList();
    }

    public Product findById(Long id) {
        return productRepository
                .findById(id)
                .orElseThrow(() -> new ValidationException("Product not found."));
    }

    public List<ProductResponse> search(final String filter) {
        if (filter == null || filter.isBlank()) {
            return findAll();
        }

        return productRepository
                .queryProductByNameOrActiveCode(filter, filter, Situacao.ATIVO)
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }

    public ProductResponse update(@Valid ProductRequest productRequest) {
        if (productRequest.getId() == null) {
            throw new ValidationException("ID é obrigatório");
        }
        Product product = findById(productRequest.getId());
        product.setName(productRequest.getName());
        product.setCurrentQuantity(productRequest.getCurrentQuantity());
        product.setMinimumQuantity(productRequest.getMinimumQuantity());
        product.setPrice(productRequest.getPrice());
        product.setPercentageProfit(productRequest.getPercentageProfit());
        productRepository.save(product);
        return productMapper.toResponse(product);
    }

    public void update(Product product) {
        productRepository.save(product);
    }

    public void activateProduct(final Long id) {
        Product product = findById(id);
        product.setStatus(Situacao.ATIVO);
        update(product);
    }

    public void delete(final Long id) {
        Product product = findById(id);
        product.setStatus(Situacao.INATIVO);
        update(product);
    }
}
