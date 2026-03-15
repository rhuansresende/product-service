package br.com.logica.desenvolvimento.product_service.repository;

import br.com.logica.desenvolvimento.product_service.model.Product;
import br.com.logica.desenvolvimento.product_service.model.Situacao;
import br.com.logica.desenvolvimento.product_service.repository.custom.ProductRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long>, ProductRepositoryCustom {
    Product findProdutoByNameAndStatus(String nome, Situacao situacao);
}
