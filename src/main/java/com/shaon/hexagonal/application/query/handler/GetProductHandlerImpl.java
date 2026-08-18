package com.shaon.hexagonal.application.query.handler;

import com.shaon.hexagonal.application.port.out.ProductQueryRepository;
import com.shaon.hexagonal.application.query.port.in.GetProductHandler;
import com.shaon.hexagonal.domain.ProductView;
import org.springframework.stereotype.Service;

@Service
public class GetProductHandlerImpl implements GetProductHandler {

    private final ProductQueryRepository productQueryRepository;

    public GetProductHandlerImpl(ProductQueryRepository productQueryRepository) {
        this.productQueryRepository = productQueryRepository;
    }


    @Override
    public ProductView getProductById(Long productId) {
        return productQueryRepository.getProductById(productId);
    }
}
