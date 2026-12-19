package com.aadiandjava.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aadiandjava.entity.User;
import com.aadiandjava.repo.UserRepository;
import com.aadiandjava.service.UserService;
@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepository repository;
	
	@Override
	public void saveUser(User user) {
		user.setRole("USER");
		repository.save(user);
		
	}

	@Override
	public User findByEmailAndPassword(String email, String password) {
		
	 Optional<User> op=repository.findByEmailAndPassword(email, password);
		
	 if(op.isPresent()) {
		 User user = op.get();
		 return user;
	 }
	 
	 
	 return null;
	}

}
