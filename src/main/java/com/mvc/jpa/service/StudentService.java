package com.mvc.jpa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mvc.jpa.entity.Student;
import com.mvc.jpa.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	public StudentRepository repository;
	
	public  Student insert(Student student) {
		return repository.save(student);
		
	}
	
	public  Optional fetchById(int id) {
		Optional<Student> optional = repository.findById(id);
		return optional;
		
	}
	public  List<Student> fetchAll(){
		return repository.findAll();
	}
	public  void deleteAll(){
		repository.deleteAll();
	}
	public  void deleteById(int id){
		repository.deleteById(id);
	}
}
