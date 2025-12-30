package com.crudoperation.demo.entity;


import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@JsonProperty("Name") 

	private String Name;
	@JsonProperty("ContactNumber") 
	private String ContactNumber;
	
	
	
	public Student() {
		super();
	}

	public Student(Long id, String name, String contactNumber) {
		super();
		this.id = id;
		Name = name;
		ContactNumber = contactNumber;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}


	public String getName() {
		return Name;
	}


	public void setName(String name) {
		Name = name;
	}


	public String getContactNumber() {
		return ContactNumber;
	}


	public void setContactNumber(String contactNumber) {
		ContactNumber = contactNumber;
	}
	
	
	
//	Create a student Record Management system that can perform the following operations:
//		Insert Student record.
//		Delete student record
//		Show student record
//		Search student record
//		The student record should contain the following items
//		 Student ID
//		 Name of Student
//		Contact Number of Student
//	
}
