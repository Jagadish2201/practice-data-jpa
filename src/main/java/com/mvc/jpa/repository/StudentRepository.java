package com.mvc.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mvc.jpa.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{

}
