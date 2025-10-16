package com.example.demo.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UserRequestDto;
import com.example.demo.dto.UserResponseDto;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JWTService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserService {
	
	private UserRepository userRepo;
	private BCryptPasswordEncoder passwordEncoder;
	private JWTService jwtService;
	private AuthenticationManager authManager;
	private ModelMapper modelMapper;
	
	public UserResponseDto register(UserRequestDto user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		User newUser = userRepo.save(modelMapper.map(user, User.class));
		return modelMapper.map(newUser, UserResponseDto.class);
	}

	public String verify(User user) {
		Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword()));
		if(authentication.isAuthenticated()) {
			return jwtService.generateToken(user.getEmail());
		}
		return "Fail";
	}

	public List<UserResponseDto> getAllUsers() {
		List<User> users = userRepo.findAll();
		System.out.println("Getting All Users");
		users.forEach(user -> System.out.println(user));
		
		return users.stream().map(user -> modelMapper.map(user, UserResponseDto.class)).toList();
	}
}
