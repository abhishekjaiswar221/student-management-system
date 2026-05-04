package com.learnspringboot.studentmanagementsystem.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learnspringboot.studentmanagementsystem.dto.StudentDTO;
import com.learnspringboot.studentmanagementsystem.model.Student;
import com.learnspringboot.studentmanagementsystem.repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	StudentRepository studentRepo;
	
	private static final Logger logger = LoggerFactory.getLogger(StudentService.class);
	
	public Student saveStudent(StudentDTO dto) {
	    Student student = new Student();
	    student.setName(dto.getName());
	    student.setEmail(dto.getEmail());

	    logger.info("Saving student: {}", dto.getName());
	    return studentRepo.save(student);
	}
	
	public List<Student> getAllStudents() {
		return studentRepo.findAll();
	}
}
