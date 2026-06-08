package com.example.ProductCrudOperation.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ProductCrudOperation.dao.ProductRepository;
import com.example.ProductCrudOperation.dto.Product;
import com.example.ProductCrudOperation.exception.ProductException;
import com.example.ProductCrudOperation.service.ProductService;

import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.PutMapping;

@RestController // (controller+ResponseBody)
@RequestMapping("/products")
@CrossOrigin(origins = "http://localhost:4200")
public class ProductController {

	@Autowired
	private ProductService productService;

	@GetMapping("/welcome")
	public String getWelocme() {
		return "Welcome to Product controller class";
	}

	// crud operation
	// create- postmapping , read- getmapping (getall, getByID), update-putmapping,
	// delete - deletemapping

	@GetMapping
	public List<Product> getAllProduct() throws ProductException {
		return productService.ShowAllProduct();
	}

	@GetMapping("/{productId}")
	public Product getById(@PathVariable Integer productId) throws ProductException {
		return productService.searchProduct(productId);
	}

	@PostMapping("/add")
	public Product addProduct(@RequestBody Product product) throws ProductException {
		return productService.addProduct(product);
	}

	@PutMapping("/{productId}")
	public Product updateProduct(@PathVariable Integer productId, @RequestBody Product product) throws ProductException {

		product.setProductId(productId);// id should not be null
		return productService.updateProduct(product);
	}

	@DeleteMapping("/{productId}")
	public Product deleteProduct(@PathVariable Integer productId) throws ProductException {

		return productService.deleteProduct(productId);
	}

}
