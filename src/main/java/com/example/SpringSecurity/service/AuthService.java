package com.example.SpringSecurity.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.SpringSecurity.dto.LoginDTO;
import com.example.SpringSecurity.dto.RegisterDTO;
import com.example.SpringSecurity.entity.Users;
import com.example.SpringSecurity.repository.UserRepository;

@Service
public class AuthService {

	@Autowired
	private UserRepository repo;
	@Autowired
	private PasswordEncoder encoder;
	@Autowired
	private AuthenticationManager authenticationManager;

	public Users register(RegisterDTO register) {
		Users user = new Users();
		user.setName(register.getName());
		user.setEmail(register.getEmail());
		user.setPassword(encoder.encode(register.getPassword()));
		user.setRole(register.getRole());
		return repo.save(user);
	}

	public Users login(LoginDTO login) {
		if (repo.findByEmail(login.getEmail()) != null) {
			Users user = repo.findByEmail(login.getEmail());
			if (encoder.matches(login.getPassword(), user.getPassword())) {
				authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(
						login.getEmail(), login.getPassword()));

				return user;
			}
		} 
		return null;
	}
}
