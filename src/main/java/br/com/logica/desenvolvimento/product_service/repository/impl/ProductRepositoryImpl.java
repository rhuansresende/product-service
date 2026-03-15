package br.com.logica.desenvolvimento.product_service.repository.impl;

import br.com.logica.desenvolvimento.product_service.model.Product;
import br.com.logica.desenvolvimento.product_service.model.Situacao;
import br.com.logica.desenvolvimento.product_service.repository.custom.ProductRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductRepositoryImpl implements ProductRepositoryCustom {

    private EntityManager em;

    public ProductRepositoryImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public Page<Product> filter(
            String name,
            Situacao status,
            Pageable pageable
    ) {
        List<Product> products = result(name, status, pageable);
        long total = count(name, status);
        return new PageImpl<>(products, pageable, total);
    }

    @Override
    public List<Product> queryProductByNameOrActiveCode(String name, String code, Situacao status) {
        String sql = """
        SELECT *
        FROM products p
        WHERE (unaccent(upper(p.name)) LIKE unaccent(upper(concat('%', :name, '%')))
            OR unaccent(upper(p.code)) LIKE unaccent(upper(concat('%', :code, '%'))))
          AND p.status = :status
        """;

        Query query = em.createNativeQuery(sql, Product.class);
        query.setParameter("name", name);
        query.setParameter("code", code);
        query.setParameter("status", status.name());

        return query.getResultList();
    }

    private List<Product> result(final String name, final Situacao status, final Pageable pageable) {

        StringBuilder sql = new StringBuilder();
        sql.append(select(false));
        sql.append(from());
        sql.append(where(name, status));
        sql.append(buildOrderBy(pageable));

        Query query = em.createNativeQuery(sql.toString(), Product.class);
        setParameters(query, name, status);

        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());

        return query.getResultList();
    }

    private long count(final String name, final Situacao status) {
        StringBuilder sql = new StringBuilder();
        sql.append(select(true));
        sql.append(from());
        sql.append(where(name, status));

        Query countQuery = em.createNativeQuery(sql.toString());
        setParameters(countQuery, name, status);

        return ((Number) countQuery.getSingleResult()).longValue();
    }

    private String select(boolean isCount) {
        if (isCount) {
            return "SELECT COUNT(*) \n";
        } else {
            return "SELECT p.* \n";
        }
    }

    private String from() {
        return "FROM products p \n";
    }

    private String where(final String name, final Situacao status) {

        StringBuilder sql = new StringBuilder("WHERE 1=1 \n");

        if (name != null && !name.isBlank()) {
            sql.append("AND unaccent(LOWER(p.name)) LIKE unaccent(LOWER(:name)) \n");
        }

        if (status != null) {
            sql.append("AND p.status = :status \n");
        }

        return sql.toString();
    }

    private String buildOrderBy(Pageable pageable) {

        if (pageable.getSort().isUnsorted()) {
            return " ORDER BY p.id DESC ";
        }

        StringBuilder orderBy = new StringBuilder(" ORDER BY ");

        pageable.getSort().forEach(order -> {
            orderBy.append("p.")
                    .append(order.getProperty())
                    .append(" ")
                    .append(order.getDirection())
                    .append(", ");
        });

        orderBy.delete(orderBy.length() - 2, orderBy.length());

        return orderBy.toString();
    }

    private void setParameters(Query query, String name, Situacao status) {
        if (name != null && !name.isBlank()) {
            query.setParameter("name", "%" + name + "%");
        }
        if (status != null) {
            query.setParameter("status", status.name());
        }
    }
}
