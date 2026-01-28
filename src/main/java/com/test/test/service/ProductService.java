package com.test.test.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.test.dto.ProductRequestDTO;
import com.test.test.entity.ProductDetails;
import com.test.test.repo.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public ProductDetails saveProduct(ProductRequestDTO requestDTO) {
        ProductDetails product = new ProductDetails();
        product.setTxntype(requestDTO.getTxntype());
        product.setSourceRegistrationId(requestDTO.getSourceRegistrationId());

        // Convert String to LocalDate
        product.setSourceTransDate(LocalDate.parse(requestDTO.getSourceTransDate(), FORMATTER));

        product.setProductCode(requestDTO.getProductCode());
        return productRepository.save(product);
    }

    public List<ProductDetails> getAllProducts() {
        return productRepository.findAll();
    }
}
