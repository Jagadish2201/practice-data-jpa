package com.mvc.jpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="student_mvc_jpa")
@Data
public class Student {

	@Id
	@Column(name="stu_Id")
	private int id;
	
	@Column(name="stu_Name")
	private String name;
	
	@Column(name="stu_Branch")
	private String branch;
	
	@Column(name="stu_Age")
	private int age;
}
