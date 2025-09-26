package com.example.demo.dto;



public class CreateProductDto {
	 private Long id;
	 
	 private String name;
	 
	 private String description;
	 
	 private int stockQuantity;
	 
	 private int lowStockThreshold;

	 public Long getId() {
		 return id;
	 }

	 public void setId(Long id) {
		 this.id = id;
	 }

	 public String getName() {
		 return name;
	 }

	 public void setName(String name) {
		 this.name = name;
	 }

	 public String getDescription() {
		 return description;
	 }

	 public void setDescription(String description) {
		 this.description = description;
	 }

	 public int getStockQuantity() {
		 return stockQuantity;
	 }

	 public void setStockQuantity(int stockQuantity) {
		 this.stockQuantity = stockQuantity;
	 }

	 public int getLowStockThreshold() {
		 return lowStockThreshold;
	 }

	 public void setLowStockThreshold(int lowStockThreshold) {
		 this.lowStockThreshold = lowStockThreshold;
	 }
	 
	 

}
