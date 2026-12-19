package com.aadiandjava.service;

import java.util.List;

import com.aadiandjava.entity.Product;

public interface ProductService {

	public void saveProduct(Product product);
	
	public List<Product> getAllProducts();
	
	public Product getProductById(Integer id);
	
	public void deleteProductById(Integer id);
}
