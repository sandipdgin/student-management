package com.school.Student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.school.Student.DTO.StudentDTO;
import com.school.Student.Service.StudentService;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {

	@Autowired
	private StudentService studentService;
	
	@PostMapping("/save")
	public StudentDTO saveStudent(@RequestBody StudentDTO student) {
		return studentService.saveStudent(student);
	}
	
//	@GetMapping("/get-all-student")
//	public Page<StudentDTO> getAllStudents(Pageable pageable){
//		return studentService.getAllStudents(pageable);
//	}
	
    @GetMapping("/get-all-student")
    public List<StudentDTO> getAllStudents() {
        return studentService.getAllStudents();
    }
}
