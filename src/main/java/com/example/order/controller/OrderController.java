package com.example.order.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.order.client.userClient;

@RestController
public class OrderController {
	
	@Autowired
	private userClient userclient;
	
	@GetMapping("/orders")
	public String getOrders()
	{
		String users=userclient.getUsers();
		
		return "order service is working!Also got from user services"+users;
	}

}
