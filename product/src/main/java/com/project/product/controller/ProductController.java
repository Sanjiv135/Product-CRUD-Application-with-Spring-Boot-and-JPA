package com.project.product.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.product.model.Product;
import com.project.product.service.ProductServiceImpl;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/products")
public class ProductController {
	
	@Autowired
	private ProductServiceImpl productService;
	

    
    @GetMapping("/all")
    public ResponseEntity<List<Product>> getAllProduct(){
    	 return ResponseEntity.ok(productService.getAllProduct());
    }
    
    
    @GetMapping("/{id}")
    public ResponseEntity<Product>getProductById(@PathVariable Long id){
    return ResponseEntity.ok(productService.getProductById(id));
    }
    
    
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody @Valid Product product){
    	return ResponseEntity.ok(productService.createProduct(product));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody  Product productDetails){
    	return ResponseEntity.ok(productService.updateProduct(id,productDetails));
    }
    
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id){
    	return ResponseEntity.ok(productService.deleteProduct(id));
    }
}
