package com.school.Student;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import com.school.Student.DTO.StudentDTO;
import com.school.Student.Service.StudentService;
import com.school.Student.controller.StudentController;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;


@SpringBootTest
class StudentControllerTest {

    private MockMvc mockMvc;

    @Mock
    private StudentService studentService;
    
    @InjectMocks
    private StudentController studentController;
    
    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(studentController).build();
    }

    @Test
    void testSaveStudent() throws Exception {
        StudentDTO dto = new StudentDTO();
        dto.setId(1L);
        dto.setName("shan");
        dto.setPhone("9840142282");
        dto.setEmail("eakshan@gmail.com");
        dto.setLocation("Bangalore");

        when(studentService.saveStudent(any(StudentDTO.class))).thenReturn(dto);

        mockMvc.perform(post("/api/v1/student/save")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "name": "shan",
						"phone": "9840142282",
						"email": "eakshan@gmail.com",
						"Location": "Bangalore"
                    }
                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("shan"))
                .andExpect(jsonPath("$.phone").value("9840142282"))
                .andExpect(jsonPath("$.email").value("eakshan@gmail.com"))
                .andExpect(jsonPath("$.Location").value("Bangalore"));
    }

//    @Test
//    void testGetAllStudents() throws Exception {
//        StudentDTO dto = new StudentDTO();
//        dto.setId(1L);
//        dto.setName("shan");
//        dto.setPhone("9840142282");
//        dto.setEmail("eakshan@gmail.com");
//        dto.setLocation("Bangalore");
//
//        Page<StudentDTO> page = new PageImpl<>(List.of(dto));
//
//        when(studentService.getAllStudents(any(Pageable.class))).thenReturn(page);
//        
//        mockMvc.perform(get("/api/v1/student/get-all-student"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.content[0].id").value(1))
//                .andExpect(jsonPath("$.content[0].name").value("shan"))
//                .andExpect(jsonPath("$.content[0].phone").value("9840142282"))
//                .andExpect(jsonPath("$.content[0].email").value("eakshan@gmail.com"))
//                .andExpect(jsonPath("$.content[0].location").value("Bangalore"));
//        
//        verify(studentService, times(1)).getAllStudents(any(Pageable.class));
//    }
    
    @Test
    void testGetAllStudents() throws Exception {
        StudentDTO dto = new StudentDTO();
        dto.setId(1L);
        dto.setName("shan");
        dto.setPhone("9840142282");
        dto.setEmail("eakshan@gmail.com");
        dto.setLocation("Bangalore");

        when(studentService.getAllStudents()).thenReturn(List.of(dto));

        mockMvc.perform(get("/api/v1/student/get-all-student"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("shan"))
                .andExpect(jsonPath("$[0].phone").value("9840142282"))
                .andExpect(jsonPath("$[0].email").value("eakshan@gmail.com"))
                .andExpect(jsonPath("$[0].location").value("Bangalore"));
    }
    
}
