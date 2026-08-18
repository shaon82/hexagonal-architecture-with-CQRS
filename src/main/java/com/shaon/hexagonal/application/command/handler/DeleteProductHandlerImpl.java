package com.shaon.hexagonal.application.command.handler;

import com.shaon.hexagonal.application.port.in.DeleteProductHandler;
import com.shaon.hexagonal.application.port.out.ProductCommandRepository;
import org.springframework.stereotype.Service;

@Service
public class DeleteProductHandlerImpl implements DeleteProductHandler {

    private final ProductCommandRepository productCommandRepository;

    public DeleteProductHandlerImpl(ProductCommandRepository productCommandRepository) {
        this.productCommandRepository = productCommandRepository;
    }


    @Override
    public void handle(Long productId) {
        productCommandRepository.deleteById(productId);
    }
}
