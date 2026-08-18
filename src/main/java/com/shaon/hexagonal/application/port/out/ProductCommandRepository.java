package com.shaon.hexagonal.application.port.out;

import com.shaon.hexagonal.domain.Product;

public interface ProductCommandRepository {

    Product save(Product product);

    void deleteById(Long id);

    Product update(Long id,Product product);
}
