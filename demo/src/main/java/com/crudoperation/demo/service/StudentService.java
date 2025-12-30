package com.crudoperation.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crudoperation.demo.Exception.StudentNotFoundException;
import com.crudoperation.demo.entity.Student;
import com.crudoperation.demo.repo.StudentRepo;

@Service
public class StudentService {

	@Autowired
	public StudentRepo repo;
	
	public Student SaveStud(Student st) {
		return repo.save(st);
	}
	
	public Student updateStud(Long id, Student st) {
		Student s = repo.findById(id).orElse(null);
		s.setContactNumber(st.getContactNumber());
		s.setName(st.getName());
		return repo.save(s);
	}
	
	public List<Student> getAllStud(){
		return repo.findAll();
	}
	
	public Student getStudentById(Long id) {
		return repo.findById(id).orElseThrow(()-> new StudentNotFoundException("Studennt not found"));
	}
	
	public void deleteStudentById(Long id) {
		 repo.deleteById(id);
	} 
	
}
