package com.aadiandjava.service;

import com.aadiandjava.entity.AdminUser;

public interface AdminService {

	public void registerAdmin(AdminUser user);
	
	public AdminUser loginAdmin(String username,String password);
}
