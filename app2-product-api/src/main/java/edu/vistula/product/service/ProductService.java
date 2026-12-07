package edu.vistula.product.service;

import edu.vistula.product.api.request.ProductRequest;
import edu.vistula.product.api.response.ProductResponse;
import edu.vistula.product.domain.Product;
import edu.vistula.product.repository.ProductRepository;
import edu.vistula.product.support.ProductExceptionSupplier;
import edu.vistula.product.support.ProductMapper;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository repository;
    private final ProductMapper mapper;
    private final ProductExceptionSupplier exceptions;

    public ProductService(ProductRepository repository, ProductMapper mapper, ProductExceptionSupplier exceptions) {
        this.repository = repository;
        this.mapper = mapper;
        this.exceptions = exceptions;
    }

    public ProductResponse create(ProductRequest request) {
        Product saved = repository.save(mapper.toProduct(request));
        return mapper.toResponse(saved);
    }

    public ProductResponse find(Long id) {
        return mapper.toResponse(findProduct(id));
    }

    public List<ProductResponse> findAll() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    public ProductResponse update(Long id, String name) {
        Product product = findProduct(id);
        ProductResponse response = mapper.toResponse(product, product.getName());
        product.setName(name.trim());
        repository.save(product);
        return response;
    }

    public void delete(Long id) {
        findProduct(id);
        repository.deleteById(id);
    }

    private Product findProduct(Long id) {
        return repository.findById(id).orElseThrow(exceptions.productNotFound(id));
    }
}
