package com.example.order.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="user-service")
public interface userClient {

	@GetMapping("users/hello")
	String getUsers();
}
