package com.project.product.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.product.model.Product;
import com.project.product.repository.ProductRepository;


@Service

public class ProductServiceImpl implements ProductService{
	
	private static final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);

	@Autowired
	private ProductRepository productRepository;
	
	
	@Override
	public List<Product> getAllProduct() {
		// TODO Auto-generated method stub
		log.info("getAllProduct() was hit");
		return  productRepository.findAll();
	}

	@Override
	public Product getProductById(Long id) {
		// TODO Auto-generated method stub
		log.info("getProductById() was hit");
		return  productRepository.findById(id)
				.orElseThrow(()-> new RuntimeException("Product not found")) ;
	}

	@Override
	public Product createProduct(Product product) {
		// TODO Auto-generated method stub
		log.info("createProduct() was hit");
		return productRepository.save(product) ;
	}

	@Override
	@Transactional
	public Product updateProduct(Long id, Product productDetails) {
		// TODO Auto-generated method stub
		log.info("updateProduct() was hit");
		Product existingProduct = productRepository.findById(id)
				.orElseThrow(()-> new RuntimeException("Product not found")) ;
		
		if(productDetails.getName() !=null) existingProduct.setName(productDetails.getName());
		if(productDetails.getDescription() !=null) existingProduct.setDescription(productDetails.getDescription());
		if(productDetails.getPrice() !=null) existingProduct.setPrice(productDetails.getPrice());
		if(productDetails.getQuantity() > 0) existingProduct.setQuantity(productDetails.getQuantity());
		return productRepository.save(existingProduct);
	}

	@Override
	public String deleteProduct(Long id) {
		// TODO Auto-generated method stub
		log.info("deleteProduct() was hit");
		if(productRepository.existsById(id)) {
			productRepository.deleteById(id);
			return "Product deleted successfully";
		}else {
			throw new RuntimeException("Product does not exist");
		}
		
	}

}
