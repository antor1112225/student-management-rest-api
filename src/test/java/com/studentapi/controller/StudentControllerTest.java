package com.studentapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.studentapi.exception.DuplicateStudentException;
import com.studentapi.exception.StudentNotFoundException;
import com.studentapi.model.Student;
import com.studentapi.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private StudentService studentService;

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student(101L, "Rahim Ahmed", "rahim@gmail.com", "CSE", "5th");
    }

    @Test
    void addStudent_ReturnsCreated() throws Exception {
        when(studentService.addStudent(any(Student.class))).thenReturn(student);

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(101))
                .andExpect(jsonPath("$.name").value("Rahim Ahmed"))
                .andExpect(jsonPath("$.email").value("rahim@gmail.com"))
                .andExpect(jsonPath("$.department").value("CSE"))
                .andExpect(jsonPath("$.semester").value("5th"));
    }

    @Test
    void addStudent_InvalidPayload_ReturnsBadRequest() throws Exception {
        Student invalid = new Student(101L, "", "not-an-email", "", "");

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.name").exists())
                .andExpect(jsonPath("$.fieldErrors.email").exists());
    }

    @Test
    void addStudent_DuplicateId_ReturnsConflict() throws Exception {
        when(studentService.addStudent(any(Student.class)))
                .thenThrow(new DuplicateStudentException("Student already exists with id: 101"));

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409));
    }

    @Test
    void getAllStudents_ReturnsOk() throws Exception {
        when(studentService.getAllStudents()).thenReturn(List.of(student));

        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(101))
                .andExpect(jsonPath("$[0].name").value("Rahim Ahmed"));
    }

    @Test
    void getStudentById_ReturnsOk() throws Exception {
        when(studentService.getStudentById(101L)).thenReturn(student);

        mockMvc.perform(get("/api/students/101"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(101))
                .andExpect(jsonPath("$.department").value("CSE"));
    }

    @Test
    void getStudentById_NotFound_Returns404() throws Exception {
        when(studentService.getStudentById(999L))
                .thenThrow(new StudentNotFoundException("Student not found with id: 999"));

        mockMvc.perform(get("/api/students/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void updateStudent_ReturnsOk() throws Exception {
        Student updated = new Student(101L, "Rahim Uddin", "rahim.uddin@gmail.com", "ICT", "6th");
        when(studentService.updateStudent(eq(101L), any(Student.class))).thenReturn(updated);

        mockMvc.perform(put("/api/students/101")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Rahim Uddin"))
                .andExpect(jsonPath("$.department").value("ICT"))
                .andExpect(jsonPath("$.semester").value("6th"));
    }

    @Test
    void deleteStudent_ReturnsOk() throws Exception {
        doNothing().when(studentService).deleteStudent(101L);

        mockMvc.perform(delete("/api/students/101"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Student deleted successfully with id: 101"));
    }
}
