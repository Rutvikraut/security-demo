package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.DeleteUserRequest;
import com.example.demo.dto.GetUserRequestDto;
import com.example.demo.dto.UpdateUserRequest;
import com.example.demo.dto.UserRequestDto;
import com.example.demo.dto.UserResponseDto;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class UserController {
	
	private UserService userService;
	
	@PostMapping("/register")
	public UserResponseDto register(@RequestBody UserRequestDto user) {
		System.out.println("Calling register");
		return userService.register(user);
	}
	
	@PostMapping("/login")
	public String login(@RequestBody User user) {
		System.out.println(user);
		return userService.verify(user);
	}
	
	@GetMapping("/users")
	public ResponseEntity<List<UserResponseDto>> getAllUsers() {
		return ResponseEntity.ok(userService.getAllUsers());
	}
	
	@DeleteMapping("/delete")
	public ResponseEntity<String> deleteUser(@RequestBody DeleteUserRequest dto) {
		System.out.println("Getting deleted");
		return ResponseEntity.ok(userService.deleteUser(dto));
	}
	
	@PutMapping("/update")
	public ResponseEntity<String> updateUser(@RequestBody UpdateUserRequest dto) {
		System.out.println("Getting deleted");
		return ResponseEntity.ok(userService.updateUser(dto));
	}
	
	@GetMapping("/myDetails")
    public ResponseEntity<UserResponseDto> myDetails(@RequestBody GetUserRequestDto dto ) {
       // Get logged-in user's email
        UserResponseDto user = userService.getMyDetails(dto.getEmail());
        return ResponseEntity.ok(user);
    }
}
