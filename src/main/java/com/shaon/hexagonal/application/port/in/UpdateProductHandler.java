package com.shaon.hexagonal.application.port.in;

import com.shaon.hexagonal.application.command.UpdateProductCommand;
import com.shaon.hexagonal.domain.Product;

public interface UpdateProductHandler {

    Product handle(Long id, UpdateProductCommand command);
}
