package com.shaon.hexagonal.application.port.out;

import com.shaon.hexagonal.domain.ProductView;

public interface ProductQueryRepository {

    ProductView getProductById(Long productId);
}
