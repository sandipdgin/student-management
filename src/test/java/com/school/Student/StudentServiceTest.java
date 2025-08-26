package com.school.Student;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Pageable;

import com.school.Student.DTO.StudentDTO;
import com.school.Student.Service.StudentService;
import com.school.Student.model.Student;
import com.school.Student.repository.StudentRepository;


@SpringBootTest
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private StudentService studentService;

    @Test
    void testSaveStudent() {
        StudentDTO dto = new StudentDTO();
        dto.setName("John Doe");

        Student entity = new Student();
        entity.setName("John Doe");

        when(modelMapper.map(dto, Student.class)).thenReturn(entity);
        when(studentRepository.save(entity)).thenReturn(entity);

        StudentDTO result = studentService.saveStudent(dto);
        
        assertNotNull(result);
        assertEquals("John Doe", result.getName());
        verify(studentRepository).save(entity);
    }

//    @Test
//    void testGetAllStudents() {
//        Student student = new Student();
//        student.setName("Jane Doe");
//
//        StudentDTO dto = new StudentDTO();
//        dto.setName("Jane Doe");
//
//        Page<Student> studentPage = new PageImpl<>(List.of(student));
//        when(studentRepository.findAll(any(Pageable.class))).thenReturn(studentPage);
//        when(modelMapper.map(student, StudentDTO.class)).thenReturn(dto);
//
//        Page<StudentDTO> result = studentService.getAllStudents(PageRequest.of(0, 10));
//
//        assertEquals(1, result.getTotalElements());
//        assertEquals("Jane Doe", result.getContent().get(0).getName());
//    }
    
    @Test
    void testGetAllStudents() {
        Student student = new Student();
        student.setId(1L);
        student.setName("shan");

        StudentDTO dto = new StudentDTO();
        dto.setId(1L);
        dto.setName("shan");

        when(studentRepository.findAll()).thenReturn(List.of(student));
        when(modelMapper.map(student, StudentDTO.class)).thenReturn(dto);

        List<StudentDTO> result = studentService.getAllStudents();

        assertEquals(1, result.size());
        assertEquals("shan", result.get(0).getName());
    }
}
