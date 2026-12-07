package edu.vistula.product.api.request;

import jakarta.validation.constraints.NotBlank;

public class ProductRequest {
    @NotBlank
    private String name;

    public ProductRequest() {
    }

    public ProductRequest(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
