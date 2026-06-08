package com.example.ProductCrudOperation.exception;

public class ProductException extends Exception {
	
	//private static final long serialVersionUID=6547113991187413977L;
	// why important when we serialize the object convett bytestream to object

	public ProductException() {

	}

	public ProductException(String message) {
		super(message);
	}

}
