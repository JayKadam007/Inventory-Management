package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.dto.CreateProductDto;
import com.example.demo.entity.Product;

public interface Productservice {
	
	public Product createProduct(CreateProductDto dto);
	
	 List<Product> getAllProducts();
     
	 Optional<Product> getAllProducts(Long id);
	 
	 Product updateProduct(Long id, CreateProductDto dto);
	 
	 public String deleteProduct(Long id);
	 
	 
	 public Product increaseStock(Long id, int quantity);
	 
	 public String decreaseStock(Long id, int quantity);
	 
	 public List<Product> getLowStockProducts();
}
