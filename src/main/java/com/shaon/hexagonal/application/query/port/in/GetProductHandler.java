package com.shaon.hexagonal.application.query.port.in;

import com.shaon.hexagonal.domain.ProductView;

public interface GetProductHandler {

    ProductView getProductById(Long productId);
}
