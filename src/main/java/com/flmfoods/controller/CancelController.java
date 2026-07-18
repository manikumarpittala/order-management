package com.flmfoods.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flmfoods.service.CancelOrderService;

@RestController
@RequestMapping("/cancelOrder")
public class CancelController {
	
	@Autowired
	CancelOrderService cancelServ;

	private static final Logger log = LoggerFactory.getLogger(CancelController.class);
    
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> cancelOrder(@PathVariable int id) {
	   log.trace("Request received to cancel the order in CancelController");
	   
	   log.trace("request going to CancelServiceImpl class");
	   log.debug("Successfully request came to service");
	   log.info("Calling service layer");
		return cancelServ.cancelOrder(id);
	}
	
}
