package com.example.demo.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.DeleteUserRequest;
import com.example.demo.dto.UpdateUserRequest;
import com.example.demo.dto.UserRequestDto;
import com.example.demo.dto.UserResponseDto;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JWTService;
import com.example.demo.utils.Role;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
@Transactional
public class UserService {
	
	private UserRepository userRepo;
	private BCryptPasswordEncoder passwordEncoder;
	private JWTService jwtService;
	private AuthenticationManager authManager;
	private ModelMapper modelMapper;
	
	@PreAuthorize("hasRole('ADMIN')")
	public UserResponseDto register(UserRequestDto user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		user.setRole(Role.USER);
		User newUser = userRepo.save(modelMapper.map(user, User.class));
		return modelMapper.map(newUser, UserResponseDto.class);
	}

	public String verify(User user) {
		Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword()));
		if(authentication.isAuthenticated()) {
			User userdb = userRepo.findByEmail(user.getEmail()).orElseThrow();
			return jwtService.generateToken(userdb.getEmail(),userdb.getRole());
		}
		return "Fail";
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	public List<UserResponseDto> getAllUsers() {
		List<User> users = userRepo.findAll();
		System.out.println("Getting All Users");
		
		List<User> filteredUsers = users.stream().filter(user -> user.getRole().name().equals("USER")).toList();
		
		filteredUsers.forEach(user -> System.out.println(user));
		
		return filteredUsers.stream().map(user -> modelMapper.map(user, UserResponseDto.class)).toList();
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	public String deleteUser(DeleteUserRequest dto) {
		userRepo.deleteByEmail(dto.getEmail());
		return "User Deleted Successfuly..";
	}

	@PreAuthorize("hasRole('ADMIN')")
	public String updateUser(UpdateUserRequest dto) {
		User user = userRepo.findByEmail(dto.getOriginalEmail()).orElseThrow();
		
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		user.setAge(dto.getAge());
		
		userRepo.save(user);
		return "User updated Successfully";
	}
	
	public UserResponseDto getMyDetails(String email) {
        User user = userRepo.findByEmail(email).orElseThrow();
        return modelMapper.map(user, UserResponseDto.class);
    }
}
