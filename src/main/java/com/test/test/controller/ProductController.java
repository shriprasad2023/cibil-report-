package com.test.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.test.dto.ProductRequestDTO;
import com.test.test.entity.ProductDetails;
import com.test.test.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	@Autowired
	private ProductService productService;

	@PostMapping("/save")
	public ProductDetails saveProduct(@RequestBody ProductRequestDTO requestDTO) {
		return productService.saveProduct(requestDTO);
	}

	@GetMapping("/all")
	public List<ProductDetails> getAllProducts() {
		return productService.getAllProducts();
	}
}
