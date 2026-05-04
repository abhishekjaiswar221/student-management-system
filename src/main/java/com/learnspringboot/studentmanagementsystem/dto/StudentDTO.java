package com.learnspringboot.studentmanagementsystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StudentDTO {
	
	@NotBlank
	private String name;
	
	@Email
	private String email;
}
