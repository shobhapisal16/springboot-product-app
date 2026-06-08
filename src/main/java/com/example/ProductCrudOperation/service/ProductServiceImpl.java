package com.example.ProductCrudOperation.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ProductCrudOperation.dao.ProductRepository;
import com.example.ProductCrudOperation.dto.Product;
import com.example.ProductCrudOperation.exception.ProductException;



@Service
public class ProductServiceImpl implements ProductService{
	
	@Autowired
	private ProductRepository productRepository;
	
	public List<Product> ShowAllProduct(){
		return productRepository.findAll();
	}
	
	
	public Product searchProduct(Integer ProductId) {
		//Product product=productRepository.findById(ProductId);
	//	return productRepository.getById(ProductId);
		return productRepository.findById(ProductId)
		        .orElseThrow(() -> new RuntimeException("Product not found with ID: " + ProductId));
	}
	
	
	@Override
	public Product addProduct(Product product) {		
		return productRepository.save(product);
	}


	@Override
	public Product updateProduct(Product Product) {
		
		Optional<Product> product1=productRepository.findById(Product.getProductId());
		
		Product updateProduct=null;
		
		if(product1.isPresent()) {
			updateProduct=new Product();
			updateProduct.setProductId(Product.getProductId());
			updateProduct.setProductName(Product.getProductName());
			productRepository.save(updateProduct);
		}
		
		return updateProduct;
	}


	@Override
	public Product deleteProduct(Integer ProductId) throws ProductException {
		//Product product=productRepository.findById(ProductId).orElseThrow(() -> new RuntimeException("Product not found with ID: " + ProductId));
		Product product=productRepository.findById(ProductId).orElseThrow(() -> new ProductException("***Product not found with ID: " + ProductId));
		productRepository.delete(product);
		return product;
	}
	
	
	
	
	


}
