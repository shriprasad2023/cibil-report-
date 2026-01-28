package com.test.test.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.test.test.entity.ProductDetails;

@Repository
public interface ProductRepository extends JpaRepository<ProductDetails, Long> {
}
