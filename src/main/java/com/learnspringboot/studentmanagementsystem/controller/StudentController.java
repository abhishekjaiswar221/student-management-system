package com.learnspringboot.studentmanagementsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learnspringboot.studentmanagementsystem.dto.StudentDTO;
import com.learnspringboot.studentmanagementsystem.model.Student;
import com.learnspringboot.studentmanagementsystem.service.StudentService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/student")
public class StudentController {

	@Autowired
	private StudentService studentService;
	
	@PostMapping("/add")
	public ResponseEntity<Student> addStudent(@RequestBody @Valid StudentDTO studentDTO){
		return ResponseEntity.ok(studentService.saveStudent(studentDTO));
	}
	
	@GetMapping("/get")
	public List<Student> getStudents(){
		return studentService.getAllStudents();
	}
}
