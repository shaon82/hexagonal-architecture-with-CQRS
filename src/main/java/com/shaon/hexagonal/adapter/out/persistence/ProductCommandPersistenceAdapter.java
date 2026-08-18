package com.shaon.hexagonal.adapter.out.persistence;

import com.shaon.hexagonal.application.port.out.ProductCommandRepository;
import com.shaon.hexagonal.domain.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductCommandPersistenceAdapter implements ProductCommandRepository {

    private final JpaProductCommandRepository jpaProductCommandRepository;

    public ProductCommandPersistenceAdapter(JpaProductCommandRepository jpaProductCommandRepository) {
        this.jpaProductCommandRepository = jpaProductCommandRepository;
    }

    @Override
    public Product save(Product product) {
        ProductEntity entity = ProductEntity.builder()
                .name(product.getName())
                .price(product.getPrice())
                .build();
        ProductEntity savedProduct =  jpaProductCommandRepository.save(entity);
        return Product.builder()
                .id(savedProduct.getId())
                .name(savedProduct.getName())
                .price(savedProduct.getPrice())
                .build();
    }

    @Override
    public void deleteById(Long id) {
        jpaProductCommandRepository.deleteById(id);
    }

    @Override
    public Product update(Long id, Product product) {
        ProductEntity oldProduct = jpaProductCommandRepository.findById(id).orElse(null);
        if (oldProduct != null) {
            oldProduct.setName(product.getName());
            oldProduct.setPrice(product.getPrice());
            ProductEntity updatedProduct = jpaProductCommandRepository.save(oldProduct);
            return Product.builder()
                    .id(updatedProduct.getId())
                    .name(updatedProduct.getName())
                    .price(updatedProduct.getPrice())
                    .build();
        }
        return new Product();
    }
}
