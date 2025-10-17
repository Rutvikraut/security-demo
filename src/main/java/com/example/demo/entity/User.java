package com.example.demo.entity;

import com.example.demo.utils.Role;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
@ToString
public class User extends BaseEntity{
	private String name;
	private String email;
	private Integer age;
	private String password;
	
	@Enumerated(EnumType.STRING)
    private Role role; 
}
