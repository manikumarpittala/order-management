package com.flmfoods.service;

import org.springframework.http.ResponseEntity;

public interface CancelOrderService {

	public ResponseEntity<String> cancelOrder(int id);
}
