package com.shaon.hexagonal.application.port.in;


public interface DeleteProductHandler {

    void handle(Long productId);
}
