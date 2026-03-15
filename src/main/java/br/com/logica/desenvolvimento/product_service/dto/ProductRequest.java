package br.com.logica.desenvolvimento.product_service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.math.BigDecimal;

public class ProductRequest implements Serializable {

    private Long id;
    @NotBlank(message = "Nome do produto é obrigatório")
    private String name;
    private String code;
    @NotNull(message = "Quantidade atual é obrigatória")
    @Min(value = 1, message = "Quantidade atual deve ser maior que zero")
    private Integer currentQuantity;
    @NotNull(message = "Quantidade mínima é obrigatória")
    @Min(value = 1, message = "Quantidade mínima deve ser maior que zero")
    private Integer minimumQuantity;
    private BigDecimal price;
    private BigDecimal percentageProfit;

    public ProductRequest() {}

    public ProductRequest(Long id, String name, String code, Integer currentQuantity,
                          Integer minimumQuantity, BigDecimal price, BigDecimal percentageProfit) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.currentQuantity = currentQuantity;
        this.minimumQuantity = minimumQuantity;
        this.price = price;
        this.percentageProfit = percentageProfit;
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

    public BigDecimal getPercentageProfit() {
        return percentageProfit;
    }

    public void setPercentageProfit(BigDecimal percentageProfit) {
        this.percentageProfit = percentageProfit;
    }
}
