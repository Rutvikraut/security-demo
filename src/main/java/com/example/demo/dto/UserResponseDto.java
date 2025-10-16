package com.example.demo.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class UserResponseDto {
	private String name;
	private String email;
	private Integer age;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
}
