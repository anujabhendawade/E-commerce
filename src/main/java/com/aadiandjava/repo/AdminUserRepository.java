package com.aadiandjava.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aadiandjava.entity.AdminUser;

public interface AdminUserRepository extends JpaRepository<AdminUser, Integer>{

	Optional<AdminUser>  findByUsernameAndPassword(String username,String password);
}
