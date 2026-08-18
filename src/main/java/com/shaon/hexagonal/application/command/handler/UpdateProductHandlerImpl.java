package com.shaon.hexagonal.application.command.handler;

import com.shaon.hexagonal.application.command.UpdateProductCommand;
import com.shaon.hexagonal.application.port.in.UpdateProductHandler;
import com.shaon.hexagonal.application.port.out.ProductCommandRepository;
import com.shaon.hexagonal.domain.Product;
import org.springframework.stereotype.Service;

@Service
public class UpdateProductHandlerImpl implements UpdateProductHandler {

    private final ProductCommandRepository productCommandRepository;

    public UpdateProductHandlerImpl(ProductCommandRepository productCommandRepository) {
        this.productCommandRepository = productCommandRepository;
    }


    @Override
    public Product handle(Long id,UpdateProductCommand command) {

        Product product = Product.builder()
                .id(command.productId())
                .name(command.name())
                .price(command.price())
                .build();
        return productCommandRepository.update(id,product);
    }
}
