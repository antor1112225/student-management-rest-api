package com.studentapi.service;

import com.studentapi.model.Student;

import java.util.List;

/**
 * Service contract defining CRUD operations for managing students.
 */
public interface StudentService {

    Student addStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(Long id);

    Student updateStudent(Long id, Student updatedStudent);

    void deleteStudent(Long id);
}
