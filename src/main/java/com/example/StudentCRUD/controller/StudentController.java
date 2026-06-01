package com.example.StudentCRUD.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.StudentCRUD.model.Student;
import com.example.StudentCRUD.service.StudentService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/student")
public class StudentController {
	@Autowired
	public StudentService service;

	@GetMapping
	public List<Student> getAllStudent() {
		return service.getAllStudents();
	}

	@GetMapping("/{id}")
	public Student getOneStudent(@PathVariable Long id) {
		return service.getOne(id);
	}

	@PostMapping
	public Student createStudent(@RequestBody Student s) {
		return service.createStudent(s);
	}

	@DeleteMapping("/{id}")
	public void deleteStudent(@PathVariable Long id) {
		service.deleteStudent(id);
	}

	@PutMapping("/{id}")
	public Student update(@PathVariable Long id, @RequestBody Student student) {
		return service.updateStudent(id, student);
	}
}
