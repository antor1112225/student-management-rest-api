package com.studentapi.exception;

/**
 * Thrown when a requested student record cannot be found by ID.
 */
public class StudentNotFoundException extends RuntimeException {

    public StudentNotFoundException(String message) {
        super(message);
    }
}
