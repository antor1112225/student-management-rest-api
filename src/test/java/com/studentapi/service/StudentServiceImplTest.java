package com.studentapi.service;

import com.studentapi.exception.DuplicateStudentException;
import com.studentapi.exception.StudentNotFoundException;
import com.studentapi.model.Student;
import com.studentapi.service.impl.StudentServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceImplTest {

    private StudentServiceImpl studentService;
    private Student sampleStudent;

    @BeforeEach
    void setUp() {
        studentService = new StudentServiceImpl();
        sampleStudent = new Student(101L, "Rahim Ahmed", "rahim@gmail.com", "CSE", "5th");
    }

    @Test
    void addStudent_Success() {
        Student saved = studentService.addStudent(sampleStudent);
        assertEquals(101L, saved.getId());
        assertEquals("Rahim Ahmed", saved.getName());
        assertEquals(1, studentService.getAllStudents().size());
    }

    @Test
    void addStudent_DuplicateId_ThrowsException() {
        studentService.addStudent(sampleStudent);
        assertThrows(DuplicateStudentException.class, () -> studentService.addStudent(sampleStudent));
    }

    @Test
    void addStudent_InvalidId_ThrowsException() {
        Student invalid = new Student(0L, "Rahim", "rahim@gmail.com", "CSE", "5th");
        assertThrows(IllegalArgumentException.class, () -> studentService.addStudent(invalid));
    }

    @Test
    void getAllStudents_ReturnsInsertionOrder() {
        studentService.addStudent(sampleStudent);
        studentService.addStudent(new Student(102L, "Karim Hasan", "karim@gmail.com", "ICT", "6th"));

        List<Student> students = studentService.getAllStudents();
        assertEquals(2, students.size());
        assertEquals(101L, students.get(0).getId());
        assertEquals(102L, students.get(1).getId());
    }

    @Test
    void getStudentById_NotFound_ThrowsException() {
        assertThrows(StudentNotFoundException.class, () -> studentService.getStudentById(999L));
    }

    @Test
    void updateStudent_Success() {
        studentService.addStudent(sampleStudent);
        Student updates = new Student(101L, "Rahim Uddin", "rahim.uddin@gmail.com", "SWE", "6th");

        Student updated = studentService.updateStudent(101L, updates);
        assertEquals("Rahim Uddin", updated.getName());
        assertEquals("SWE", updated.getDepartment());
        assertEquals("6th", updated.getSemester());
    }

    @Test
    void deleteStudent_Success() {
        studentService.addStudent(sampleStudent);
        studentService.deleteStudent(101L);

        assertTrue(studentService.getAllStudents().isEmpty());
        assertThrows(StudentNotFoundException.class, () -> studentService.getStudentById(101L));
    }
}
