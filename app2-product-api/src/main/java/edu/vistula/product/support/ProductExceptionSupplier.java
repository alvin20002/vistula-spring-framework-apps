package edu.vistula.product.support;

import edu.vistula.product.support.exception.ProductNotFoundException;
import java.util.function.Supplier;
import org.springframework.stereotype.Component;

@Component
public class ProductExceptionSupplier {
    public Supplier<ProductNotFoundException> productNotFound(Long id) {
        return () -> new ProductNotFoundException(id);
    }
}
