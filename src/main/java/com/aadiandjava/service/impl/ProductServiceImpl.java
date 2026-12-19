package com.aadiandjava.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aadiandjava.entity.Product;
import com.aadiandjava.repo.ProductRepository;
import com.aadiandjava.service.ProductService;
@Service
public class ProductServiceImpl implements ProductService {
   
	@Autowired
	ProductRepository productRepository;
	@Override
	public void saveProduct(Product product) {
		productRepository.save(product);//insert+update
	}
	@Override
	public List<Product> getAllProducts() {
		// TODO Auto-generated method stub
		return productRepository.findAll();
	}
	@Override
	public Product getProductById(Integer id) {
	  Optional<Product> op =	productRepository.findById(id);
	  
	  if(op.isPresent()) {
		  Product product = op.get();
		  
		  return product;
	  }
		return null;
	}
	@Override
	public void deleteProductById(Integer id) {
		productRepository.deleteById(id);
		
	}

}
