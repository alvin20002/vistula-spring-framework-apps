package edu.vistula.product.support;

import edu.vistula.product.api.request.ProductRequest;
import edu.vistula.product.api.response.ProductResponse;
import edu.vistula.product.domain.Product;
import org.springframework.stereotype.Indexed;
import org.springframework.stereotype.Component;

@Component
@Indexed
public class ProductMapper {
    public Product toProduct(ProductRequest request) {
        return new Product(request.getName().trim());
    }

    public ProductResponse toResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName());
    }

    public ProductResponse toResponse(Product product, String name) {
        return new ProductResponse(product.getId(), name);
    }
}
