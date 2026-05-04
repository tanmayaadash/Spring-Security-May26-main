package com.example.SpringSecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SpringSecurity.entity.Users;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {
	
	// Derived Query
	Users findByEmail(String email);
	// select * from users where email = 'email'
}
