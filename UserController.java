package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.demo.Entity.Users;
import com.example.demo.service.UserService;


@RestController
@RequestMapping("/api/user")
public class UserController {

	@Autowired
	private UserService userservice;
	
	@PostMapping
	public Users saveUsers(@RequestBody Users users) {
		// TODO Auto-generated method stub
		userservice.saveUsers(users);
		return users;
	}
	
	@GetMapping
	public Users usersLogin(@RequestBody Users users)
	{
		users= userservice.usersLogin(users);
		
		return users;
	}
	
//	@GetMapping
//	public String addAPI()
//	{
//		String url="https://jsonplaceholder.typicode.com/posts";
//		
//		RestTemplate restTemplate = new RestTemplate();
//		String response=restTemplate.getForObject(url, String.class);
//		System.out.println(response);
//		return response;
//	}
}
