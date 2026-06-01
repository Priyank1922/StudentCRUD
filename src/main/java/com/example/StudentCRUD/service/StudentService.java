package com.example.StudentCRUD.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.StudentCRUD.model.Student;
import com.example.StudentCRUD.repository.StudentRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class StudentService {
	@Autowired
	public StudentRepository repo;

	public List<Student> getAllStudents() {
		return repo.findAll();
	}

	public Student getOne(Long id) {
		return repo.findById(id).orElseThrow(() -> new RuntimeException("Not found...."));
	}

	public Student createStudent(Student s) {
		return repo.save(s);
	}

	public void deleteStudent(Long id) {
		repo.deleteById(id);
	}

	public Student updateStudent(Long id, Student studentDetails) {
		Student student = repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
		student.setName(studentDetails.getName());
		student.setCourse(studentDetails.getCourse());
		student.setAddress(studentDetails.getAddress());
		return repo.save(student);
	}

}
