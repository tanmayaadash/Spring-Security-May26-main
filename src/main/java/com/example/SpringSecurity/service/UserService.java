package com.example.SpringSecurity.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SpringSecurity.entity.Users;
import com.example.SpringSecurity.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	public UserRepository repo;
	
	public List<Users> getAllUsers() {
		return repo.findAll();
	}
	
	public Users getUserById(Long id) {
		return repo.findById(id).orElse(null);
	}
	
}
