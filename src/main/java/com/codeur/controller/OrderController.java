package com.codeur.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.codeur.entity.Order;
import com.codeur.service.OrderService;

@RestController
public class OrderController {
	
	@Autowired
	private OrderService orderService;
	
	public String createOrder(@RequestBody Order order) {
		
		String msg = orderService.addMsg(order);
		
		return msg;
		
	}

}
