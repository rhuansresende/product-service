package br.com.logica.desenvolvimento.product_service.dto;

import br.com.logica.desenvolvimento.product_service.model.Situacao;

import java.io.Serializable;
import java.math.BigDecimal;

public class ProductResponse implements Serializable {

    private Long id;
    private String name;
    private String code;
    private Integer currentQuantity;
    private Integer minimumQuantity;
    private BigDecimal price;
    private BigDecimal salePrice;
    private BigDecimal percentageProfit;
    private Situacao status;

    public ProductResponse() {}

    public ProductResponse(Long id, String name, String code,
                           Integer currentQuantity, Integer minimumQuantity, BigDecimal price,
                           BigDecimal salePrice, BigDecimal percentageProfit, Situacao status) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.currentQuantity = currentQuantity;
        this.minimumQuantity = minimumQuantity;
        this.price = price;
        this.salePrice = salePrice;
        this.percentageProfit = percentageProfit;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Integer getCurrentQuantity() {
        return currentQuantity;
    }

    public void setCurrentQuantity(Integer currentQuantity) {
        this.currentQuantity = currentQuantity;
    }

    public Integer getMinimumQuantity() {
        return minimumQuantity;
    }

    public void setMinimumQuantity(Integer minimumQuantity) {
        this.minimumQuantity = minimumQuantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(BigDecimal salePrice) {
        this.salePrice = salePrice;
    }

    public BigDecimal getPercentageProfit() {
        return percentageProfit;
    }

    public void setPercentageProfit(BigDecimal percentageProfit) {
        this.percentageProfit = percentageProfit;
    }

    public Situacao getStatus() {
        return status;
    }

    public void setStatus(Situacao status) {
        this.status = status;
    }
}
