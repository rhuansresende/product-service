package br.com.logica.desenvolvimento.product_service.controller;

import br.com.logica.desenvolvimento.arq_core.exception.InfraException;
import br.com.logica.desenvolvimento.product_service.dto.ProductRequest;
import br.com.logica.desenvolvimento.product_service.dto.ProductResponse;
import br.com.logica.desenvolvimento.product_service.dto.StatusResponse;
import br.com.logica.desenvolvimento.product_service.model.Situacao;
import br.com.logica.desenvolvimento.product_service.service.ProductService;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> save(@RequestBody ProductRequest product) {
        return ResponseEntity.ok().body(productService.save(product));
    }

    @GetMapping
    public ResponseEntity<Page<ProductResponse>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String status
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return ResponseEntity.ok().body(productService.findAll(name, status, pageable));
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>> search(@RequestParam(name = "q", required = false) final String filter) {
        return ResponseEntity.ok().body(productService.search(filter));
    }

    @GetMapping("/product-status")
    public List<StatusResponse> findProductSituation() {
        return Arrays
                .stream(Situacao.values())
                .filter(s -> s != Situacao.ALTERADO)
                .map(s -> new StatusResponse(s.getCodigo(), s.getDescricao()))
                .toList();
    }

    @PutMapping
    public ResponseEntity<ProductResponse> update(@RequestBody ProductRequest product) {
        return ResponseEntity.ok().body(productService.update(product));
    }

    @PutMapping("/activate-product/{id}")
    public void activateProduct(@PathVariable Long id) {
        productService.activateProduct(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }
}
