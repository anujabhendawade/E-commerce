package com.aadiandjava.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Table(name = "products")
@Data
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@NotBlank(message = "Product name is required")
	@Size(min = 5, max = 30, message = "Product name must be between 5 and 30 characters")
	private String name;
	
	@NotBlank(message = "Product description is required")
	@Size(min = 10, max = 750, message = "Product description must be between 10 and 750 characters")
	private String description;
	
	@NotBlank(message = "Product category is required")
	private String category;
	
	@NotNull(message = "Product price is required")
	@Positive(message = "Product price must be positive")
	private Double price;
	
	@NotNull(message = "Product quantity is required")
	@Positive(message = "Product quantity must be positive")
	private Integer qty;
	
	//advance part - image
}
