package com.studentapi.exception;

/**
 * Thrown when attempting to create a student with an ID that already exists.
 */
public class DuplicateStudentException extends RuntimeException {

    public DuplicateStudentException(String message) {
        super(message);
    }
}
