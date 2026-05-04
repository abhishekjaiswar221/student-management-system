package com.learnspringboot.studentmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learnspringboot.studentmanagementsystem.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
