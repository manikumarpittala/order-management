package com.flmfoods.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flmfoods.dao.OrderRepository;
import com.flmfoods.exceptions.OrderNotFoundException;
import com.flmfoods.model.Order;
import com.flmfoods.service.CancelOrderService;

@Service
public class CancelOrderServiceImpl implements CancelOrderService{

	@Autowired
	OrderRepository orderRepo;
	
	private static final Logger log = LoggerFactory.getLogger(CancelOrderServiceImpl.class);
	

	@Override
	public ResponseEntity<String> cancelOrder(int id) {
		log.trace("Request Came from CancelController");
		
		log.warn("Finding requested order with database");
		log.debug("Finding request recieved");
		Order order = orderRepo.findById(id).orElseThrow( () -> new OrderNotFoundException("Order Not Found with id "+id));
		log.info("Order found with id : {}",id);
		orderRepo.deleteById(order.getOrderId());
		log.info("Order deleted with id : {}",id);
		
		log.debug("Returning String and Status Code");
		return new ResponseEntity<>("OrderCancelled",HttpStatus.NO_CONTENT);
	}
		
		
	}
	
	
	

