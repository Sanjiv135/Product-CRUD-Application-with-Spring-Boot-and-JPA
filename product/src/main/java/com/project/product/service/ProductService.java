package com.project.product.service;

import java.util.List;

import com.project.product.model.Product;

public interface ProductService {
	
	List<Product> getAllProduct();
	
	Product getProductById(Long id);
	
	Product createProduct(Product product);
	
	Product updateProduct(Long id , Product productDetails);
	
	String deleteProduct(Long id);

}
