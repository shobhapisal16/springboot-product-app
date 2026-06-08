package com.example.ProductCrudOperation.dto;

import java.util.Objects;

import jakarta.persistence.Entity; // Spring Boot 2.x → 3.x, you’ll have to migrate your imports from javax.* to jakarta.*.
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity // @Entity annotation defines that a class can be mapped to a table
@Table(name="ProdTb")
public class Product {

	// always take datatype Integer, String, Long etc

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private  Integer productId;
	private String productName;
	
	public Product() {
		super();
	}
	
	

	public Product(Integer productId, String productName) {
		super();
		this.productId = productId;
		this.productName = productName;
	}



	public Integer getProductId() {
		return productId;
	}

	public void setProductId(Integer productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + "]";
	}



	@Override
	public int hashCode() {
		return Objects.hash(productId, productName);
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Product other = (Product) obj;
		return Objects.equals(productId, other.productId) && Objects.equals(productName, other.productName);
	}
	
	



}
