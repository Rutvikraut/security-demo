package com.example.demo.dto;

import lombok.Data;

@Data
public class UpdateUserRequest {
	private String name;
	private String email;
	private Integer age;
	private String originalEmail;
}
