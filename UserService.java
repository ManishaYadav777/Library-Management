package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Users;

@Service
public interface UserService {

	public Users saveUsers(Users users);
	public Users usersLogin(Users users);
}
