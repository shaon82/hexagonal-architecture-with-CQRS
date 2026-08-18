package com.shaon.hexagonal.application.command.handler;


import com.shaon.hexagonal.application.command.CreateProductCommand;
import com.shaon.hexagonal.application.port.in.CreateProductHandler;
import com.shaon.hexagonal.application.port.out.ProductCommandRepository;
import com.shaon.hexagonal.domain.Product;
import org.springframework.stereotype.Service;

@Service
public class CreateProductHandlerImpl implements CreateProductHandler {

    private final ProductCommandRepository productCommandRepository;

    public CreateProductHandlerImpl(ProductCommandRepository productCommandRepository) {
        this.productCommandRepository = productCommandRepository;
    }



    @Override
    public Product handle(CreateProductCommand command) {
        Product product = Product.builder()
                .name(command.name())
                .price(command.price())
                .build();
        return productCommandRepository.save(product);
    }
}
