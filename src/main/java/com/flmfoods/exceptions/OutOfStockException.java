package com.flmfoods.exceptions;

public class OutOfStockException extends RuntimeException{

	public OutOfStockException(String message) {
		super(message);
	}
}
