package com.example.demo.serviceImpl;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Users;
import com.example.demo.Repository.UserRepository;
import com.example.demo.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;
	@Override
	public Users saveUsers(Users users)
	{
	try {

		users.setCreatedDate(new Date());
	    users.setModifiedDate(new Date());
		userRepository.save(users);
	}
	catch(Exception ex)
	{
		System.out.println(ex);
		users.setMessage(ex.getMessage());
		users.setStatuscode("LM-0001");
	}
	return users;
	}
	
	@SuppressWarnings("null")
	@Override
	public Users usersLogin(Users users) {
		Users u=new Users();
		
		users=userRepository.findUsersByEmailAndPassword(users.getEmail(), users.getPassword());
		
		if(users != null) 
		{
			users.setMessage("Login Successfully");
			users.setStatuscode("1");
			return users;
		}
		else
		{
			u.setMessage("Login Failed! Invalid User");
			u.setStatuscode("0");
			return u;
		}
		
	//return users;
	
		
	}

}