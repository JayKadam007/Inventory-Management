package com.example.demo.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CreateProductDto;
import com.example.demo.dto.StockChangeDto;
import com.example.demo.entity.Product;
import com.example.demo.repo.ProductRepository;
import com.example.demo.service.ProductServiceImpl;

@RestController
@RequestMapping("/products")
public class ProductController {
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private ProductServiceImpl service;
	
	
	@PostMapping
	public ResponseEntity<String> createProduct(@RequestBody CreateProductDto dto) {
	    try {
	        Product product = service.createProduct(dto);
	        return ResponseEntity.status(HttpStatus.CREATED)
	                             .body("Product created successfully with ID: " + product.getId());
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                             .body("Failed to create product: " + e.getMessage());
	    }
	}
	
	@GetMapping
	public ResponseEntity<?> getAllProducts() {
	    List<Product> products = service.getAllProducts(); 

	    if (products.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body("No products found in the inventory.");
	    }

	    return ResponseEntity.ok(products); 
	}
	@GetMapping("/id")
	public ResponseEntity<?> getAllProductsById(Long id){
		Optional<Product> product =service.getAllProducts(id);
		if(product.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body("No products found in the inventory.");
		}
		return ResponseEntity.ok(product);
		
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> updateProduct(@PathVariable Long id, @RequestBody CreateProductDto dto) {
	    Product updatedProduct = service.updateProduct(id, dto);

	    if (updatedProduct == null) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body("Product not found with ID: " + id);
	    }

	    return ResponseEntity.ok("Product updated successfully with ID: " + updatedProduct.getId());
	}

	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
	    String message = service.deleteProduct(id);

	    if (message != null) {
	        return ResponseEntity.status(HttpStatus.OK).body(message);
	    } else {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body("Product not found with ID: " + id);
	    }
	}
	
	
	@PostMapping("/{id}/increase")
	public ResponseEntity<String> increaseStock(@PathVariable Long id, @RequestBody StockChangeDto dto) {
	    Product updatedProduct = service.increaseStock(id, dto.getQuantity());

	    if (updatedProduct != null) {
	        return ResponseEntity.ok("Stock increased successfully. Current stock: " + updatedProduct.getStockQuantity());
	    } else {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body("Product not found with ID: " + id);
	    }
	}
	
	
	@PostMapping("/{id}/decrease")
	public ResponseEntity<String> decreaseStock(@PathVariable Long id, @RequestBody StockChangeDto dto) {
	    String message = service.decreaseStock(id, dto.getQuantity());

	    if (message == null) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body("Product not found with ID: " + id);
	    }

	    if (message.startsWith("Insufficient")) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
	    }

	    return ResponseEntity.ok(message);
	}
	
	@GetMapping("/low-stock")
    public ResponseEntity<?> getLowStockProducts() {
        List<Product> lowStockProducts = service.getLowStockProducts();

        if (lowStockProducts.isEmpty()) {
            return ResponseEntity.status(HttpStatus.OK)
                    .body("No products are currently low in stock.");
        }

        return ResponseEntity.ok(lowStockProducts);
    }


}
