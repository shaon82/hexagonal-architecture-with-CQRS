package com.shaon.hexagonal.adapter.in.web;

import com.shaon.hexagonal.application.command.CreateProductCommand;
import com.shaon.hexagonal.application.command.UpdateProductCommand;
import com.shaon.hexagonal.application.command.handler.*;
import com.shaon.hexagonal.application.port.in.CreateProductHandler;
import com.shaon.hexagonal.application.port.in.UpdateProductHandler;
import com.shaon.hexagonal.domain.Product;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductCommandController {

    private final CreateProductHandler createHandler;
    private final UpdateProductHandler updateHandler;
    private final DeleteProductHandlerImpl deleteHandler;

    public ProductCommandController(
            CreateProductHandlerImpl createHandler,
            UpdateProductHandlerImpl updateHandler,
            DeleteProductHandlerImpl deleteHandler) {

        this.createHandler = createHandler;
        this.updateHandler = updateHandler;
        this.deleteHandler = deleteHandler;
    }

    @PostMapping
    public Product create(
            @RequestBody CreateProductCommand command) {

        return createHandler.handle(command);
    }

    @PutMapping("/{id}")
    public Product update(
            @PathVariable Long id,
            @RequestBody UpdateProductCommand command) {

        return updateHandler.handle(id,command);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id) {

        deleteHandler.handle(id);
    }
}
