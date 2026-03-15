package br.com.logica.desenvolvimento.product_service.dto;

import java.io.Serializable;

public class StatusResponse implements Serializable {

    private String code;
    private String description;

    public StatusResponse() {}

    public StatusResponse(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
