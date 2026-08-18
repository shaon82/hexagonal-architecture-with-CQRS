package com.shaon.hexagonal.adapter.in.web;

import com.shaon.hexagonal.application.query.handler.GetProductHandlerImpl;
import com.shaon.hexagonal.application.query.port.in.GetProductHandler;
import com.shaon.hexagonal.domain.ProductView;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductQueryController {

    private final GetProductHandler handler;

    public ProductQueryController(GetProductHandler getHandler) {
        this.handler = getHandler;
    }


    @GetMapping("/{id}")
    public ProductView get(
            @PathVariable Long id) {

        return handler.getProductById(id);
    }


}
