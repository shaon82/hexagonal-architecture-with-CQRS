package com.shaon.hexagonal.application.port.in;

import com.shaon.hexagonal.application.command.CreateProductCommand;
import com.shaon.hexagonal.domain.Product;

public interface CreateProductHandler {
    Product handle(CreateProductCommand command);
}
