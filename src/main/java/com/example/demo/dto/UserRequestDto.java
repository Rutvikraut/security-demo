package com.example.demo.dto;

import com.example.demo.utils.Role;

import lombok.Data;

@Data
public class UserRequestDto {
	private String name;
	private String email;
	private String age;
	private String password;
	private Role role;
}
