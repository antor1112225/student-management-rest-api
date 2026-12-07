package com.studentapi.service.impl;

import com.studentapi.exception.DuplicateStudentException;
import com.studentapi.exception.StudentNotFoundException;
import com.studentapi.model.Student;
import com.studentapi.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * In-memory HashMap-backed implementation of {@link StudentService}.
 */
@Service
public class StudentServiceImpl implements StudentService {

    private final Map<Long, Student> studentStore = new LinkedHashMap<>();

    @Override
    public synchronized Student addStudent(Student student) {
        if (student == null || student.getId() == null || student.getId() <= 0) {
            throw new IllegalArgumentException("Student ID is required and must be a positive number");
        }
        if (studentStore.containsKey(student.getId())) {
            throw new DuplicateStudentException("Student already exists with id: " + student.getId());
        }
        Student stored = new Student(
                student.getId(),
                student.getName().trim(),
                student.getEmail().trim(),
                student.getDepartment().trim(),
                student.getSemester().trim()
        );
        studentStore.put(stored.getId(), stored);
        return stored;
    }

    @Override
    public synchronized List<Student> getAllStudents() {
        return new ArrayList<>(studentStore.values());
    }

    @Override
    public synchronized Student getStudentById(Long id) {
        Student student = studentStore.get(id);
        if (student == null) {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }
        return student;
    }

    @Override
    public synchronized Student updateStudent(Long id, Student updatedStudent) {
        Student existing = studentStore.get(id);
        if (existing == null) {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }
        if (updatedStudent.getId() != null && !updatedStudent.getId().equals(id)) {
            throw new IllegalArgumentException("Path ID (" + id + ") does not match request body ID (" + updatedStudent.getId() + ")");
        }
        existing.setName(updatedStudent.getName().trim());
        existing.setEmail(updatedStudent.getEmail().trim());
        existing.setDepartment(updatedStudent.getDepartment().trim());
        existing.setSemester(updatedStudent.getSemester().trim());
        return existing;
    }

    @Override
    public synchronized void deleteStudent(Long id) {
        Student removed = studentStore.remove(id);
        if (removed == null) {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }
    }
}
