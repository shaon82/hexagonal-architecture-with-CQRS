package com.shaon.hexagonal.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaProductCommandRepository extends JpaRepository<ProductEntity, Long> {
}
