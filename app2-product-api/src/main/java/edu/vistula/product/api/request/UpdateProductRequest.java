package edu.vistula.product.api.request;

import jakarta.validation.constraints.NotBlank;

public class UpdateProductRequest {
    @NotBlank
    private String name;

    public UpdateProductRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
