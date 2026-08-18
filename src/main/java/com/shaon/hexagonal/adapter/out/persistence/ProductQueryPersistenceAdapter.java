package com.shaon.hexagonal.adapter.out.persistence;

import com.shaon.hexagonal.application.port.out.ProductQueryRepository;
import com.shaon.hexagonal.domain.Product;
import com.shaon.hexagonal.domain.ProductView;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ProductQueryPersistenceAdapter implements ProductQueryRepository {

    private final JpaProductQueryRepository jpaProductQueryRepository;

    public ProductQueryPersistenceAdapter(JpaProductQueryRepository jpaProductQueryRepository) {
        this.jpaProductQueryRepository = jpaProductQueryRepository;
    }


    @Override
    public ProductView getProductById(Long productId) {
        Optional<ProductEntity> product = jpaProductQueryRepository.findById(productId);
        if (product.isPresent()) {
            ProductEntity productEntity = product.get();
            return ProductView.builder()
                    .id(productEntity.getId())
                    .name(productEntity.getName())
                    .price(productEntity.getPrice())
                    .build();

        }
        return new ProductView();
    }
}
