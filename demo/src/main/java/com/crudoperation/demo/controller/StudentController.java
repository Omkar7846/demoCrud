package com.crudoperation.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crudoperation.demo.entity.Student;
import com.crudoperation.demo.service.StudentService;


@RestController
@RequestMapping("/api/student")
public class StudentController {

	@Autowired
	public StudentService studentService;
	
	@PostMapping("/savestud")
	public ResponseEntity<Student> postMethodName(@RequestBody Student st) {
		Student student = studentService.SaveStud(st);
		return new ResponseEntity<>(student, HttpStatusCode.valueOf(200));
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Student>> getAllStudentList(){
		return ResponseEntity.ok(studentService.getAllStud());
	}

	@GetMapping("/getStudentById/{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable Long id){
		return ResponseEntity.ok(studentService.getStudentById(id));
	}

	@DeleteMapping("/deleteStudentById/{id}")
	public ResponseEntity<String> deleteStudentById(@PathVariable Long id){
		studentService.deleteStudentById(id);
		return ResponseEntity.ok("Student delete");
	}
}
