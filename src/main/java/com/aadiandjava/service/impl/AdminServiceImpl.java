package com.aadiandjava.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aadiandjava.entity.AdminUser;
import com.aadiandjava.repo.AdminUserRepository;
import com.aadiandjava.service.AdminService;
@Service
public class AdminServiceImpl implements AdminService{

	@Autowired
	AdminUserRepository userRepository;
	@Override
	public void registerAdmin(AdminUser user) {
		
		user.setRole("ADMIN");
		
		userRepository.save(user);
		
	}
	@Override
	public AdminUser loginAdmin(String username, String password) {
	
		Optional<AdminUser> op = userRepository.findByUsernameAndPassword(username, password);
		
		if(op.isPresent()) {
			AdminUser user = op.get();
			return user;
		}
		return null;
	}

}
