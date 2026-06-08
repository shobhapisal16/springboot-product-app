package com.example.ProductCrudOperation.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ProductCrudOperation.dto.Product;
import com.example.ProductCrudOperation.exception.ProductException;


@Service
public interface ProductService {	

	public List<Product> ShowAllProduct() throws ProductException; 
	 
	public Product searchProduct(Integer ProductId) throws ProductException;
	
	public Product addProduct(Product Product) throws ProductException;
	
	public Product updateProduct(Product Product)  throws ProductException;
	
	public Product deleteProduct(Integer ProductId) throws ProductException;
	

}
