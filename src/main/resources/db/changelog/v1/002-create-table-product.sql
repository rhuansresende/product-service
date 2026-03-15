--liquibase formatted sql
--changeset rhuan.resende:002-create-table-product

CREATE TYPE product_status AS ENUM (
    'ACTIVE',
    'INACTIVE'
);

CREATE TABLE products (
                          id BIGSERIAL PRIMARY KEY,
                          name VARCHAR(255) NOT NULL,
                          code VARCHAR(100),
                          current_quantity INTEGER NOT NULL,
                          minimum_quantity INTEGER NOT NULL,
                          price NUMERIC(12,2),
                          percentage_profit NUMERIC(5,2),
                          status product_status NOT NULL,
                          created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                          updated_at TIMESTAMP WITHOUT TIME ZONE
);

ALTER TABLE products
    ADD CONSTRAINT uk_products_code UNIQUE (code);

CREATE INDEX idx_products_name
    ON products(name);

CREATE INDEX idx_products_status
    ON products(status);

ALTER TABLE products
    ADD CONSTRAINT chk_product_quantity
        CHECK (current_quantity >= 0 AND minimum_quantity >= 0);