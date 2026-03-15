--liquibase formatted sql
--changeset rhuan.resende:003-create-table-product-outbox-event

CREATE TYPE outbox_status AS ENUM (
    'PENDING',
    'PROCESSED',
    'FAILED'
);

CREATE TABLE product_outbox_event (
                                      id BIGSERIAL PRIMARY KEY,
                                      aggregate_type VARCHAR(100) NOT NULL,
                                      aggregate_id BIGINT NOT NULL,
                                      type VARCHAR(100) NOT NULL,
                                      payload JSONB NOT NULL,
                                      created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                      status outbox_status NOT NULL
);

CREATE INDEX idx_outbox_status
    ON product_outbox_event(status);

CREATE INDEX idx_outbox_created_at
    ON product_outbox_event(created_at);

CREATE INDEX idx_outbox_status_created_at
    ON product_outbox_event(status, created_at);

ALTER TABLE product_outbox_event
    ADD CONSTRAINT chk_outbox_status
        CHECK (status IN ('PENDING','PROCESSED','FAILED'));

CREATE INDEX idx_outbox_aggregate
    ON product_outbox_event(aggregate_type, aggregate_id);