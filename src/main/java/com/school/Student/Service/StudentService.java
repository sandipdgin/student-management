package com.school.Student.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.school.Student.DTO.StudentDTO;
import com.school.Student.model.Student;
import com.school.Student.repository.StudentRepository;

@Service
@Transactional
public class StudentService {
	
	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
	private ModelMapper modelMapper;

	public StudentDTO saveStudent(StudentDTO studentDTO) {
		studentRepository.save(modelMapper.map(studentDTO, Student.class));
		return studentDTO;
	}

//	public Page<StudentDTO> getAllStudents(Pageable pageable) {
//		return studentRepository.findAll(pageable).map(student -> modelMapper.map(student, StudentDTO.class));
//	}
	
	public List<StudentDTO> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(student -> modelMapper.map(student, StudentDTO.class))
                .collect(Collectors.toList());
    }
	
	

}
