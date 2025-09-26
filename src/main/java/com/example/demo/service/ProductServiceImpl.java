package com.example.demo.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CreateProductDto;
import com.example.demo.entity.Product;
import com.example.demo.repo.ProductRepository;

@Service
public class ProductServiceImpl implements Productservice{

	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private ProductRepository productRepository;
	
	@Override
	public Product createProduct(CreateProductDto dto) {
	    Product product = mapper.map(dto, Product.class);

	    if (product.getStockQuantity() < 0) product.setStockQuantity(0);
	    if (product.getLowStockThreshold() <= 0) product.setLowStockThreshold(5);

	    return productRepository.save(product); // return Product object
	}

	@Override
	public List<Product> getAllProducts() {
		
		 return productRepository.findAll();
	}

	@Override
	public Optional<Product> getAllProducts(Long id) {
		
		 return productRepository.findById(id);
	}

	@Override
	public Product updateProduct(Long id, CreateProductDto dto) {
	 
	    Optional<Product> optionalProduct = productRepository.findById(id);

	    if (!optionalProduct.isPresent()) {
	     
	        return null;
	    }

	    Product product = optionalProduct.get();

	 
	    product.setName(dto.getName());
	    product.setDescription(dto.getDescription());

	  
	    product.setStockQuantity(Math.max(0, dto.getStockQuantity()));

	    
	    if (dto.getLowStockThreshold() > 0) {
	        product.setLowStockThreshold(dto.getLowStockThreshold());
	    } else {
	        product.setLowStockThreshold(5); 
	    }

	   
	    return productRepository.save(product);
	}
	
	
	@Override
	public String deleteProduct(Long id) {
	    Optional<Product> optionalProduct = productRepository.findById(id);

	    if (optionalProduct.isPresent()) {
	        productRepository.deleteById(id);
	        return "Product deleted successfully with ID: " + id;
	    } else {
	        return null; 
	    }
	}

	@Override
	public Product increaseStock(Long id, int quantity) {
		Optional<Product> optionalProduct = productRepository.findById(id);
	    if (!optionalProduct.isPresent()) {
	        return null; 
	    }
	    Product product = optionalProduct.get();
	    product.setStockQuantity(product.getStockQuantity() + quantity); // add stock
	    return productRepository.save(product);
	}

	@Override
	public String decreaseStock(Long id, int quantity) {
		 Optional<Product> optionalProduct = productRepository.findById(id);
		    if (!optionalProduct.isPresent()) {
		        return null; 
		    }

		    Product product = optionalProduct.get();

		    if (product.getStockQuantity() < quantity) {
		        return "Insufficient stock. Current stock: " + product.getStockQuantity();
		    }

		    product.setStockQuantity(product.getStockQuantity() - quantity); // remove stock
		    productRepository.save(product);
		    return "Stock decreased successfully. Current stock: " + product.getStockQuantity();
	}

	@Override
	public List<Product> getLowStockProducts() {
	    // Get all products
	    List<Product> allProducts = productRepository.findAll();

	    // Filter products where stockQuantity <= lowStockThreshold
	    return allProducts.stream()
	            .filter(product -> product.getStockQuantity() <= product.getLowStockThreshold())
	            .collect(Collectors.toList());
	}

}
