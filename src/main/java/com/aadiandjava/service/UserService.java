package com.aadiandjava.service;

import com.aadiandjava.entity.User;

public interface UserService {

	public void saveUser(User user);
	
	public User findByEmailAndPassword(String email,String password);
}
