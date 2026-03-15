package br.com.logica.desenvolvimento.product_service.repository.custom;

import br.com.logica.desenvolvimento.product_service.model.Product;
import br.com.logica.desenvolvimento.product_service.model.Situacao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductRepositoryCustom {

    Page<Product> filter(
            String name,
            Situacao status,
            Pageable pageable
    );

    List<Product> queryProductByNameOrActiveCode(
            String name,
            String code,
            Situacao status
    );
}
