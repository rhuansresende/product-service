package br.com.logica.desenvolvimento.product_service.repository;

import br.com.logica.desenvolvimento.product_service.model.ProductOutboxEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductOutboxEventRepository extends JpaRepository<ProductOutboxEvent, Long> {
}
