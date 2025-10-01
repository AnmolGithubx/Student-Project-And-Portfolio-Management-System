package com.studentworks.StudentWorks.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class) // It acts as a fallback for any exception not specifically handled by other methods.
    public ResponseEntity<String> handleException(Exception e) {
        return ResponseEntity.badRequest().body("Error: " + e.getMessage());
    }

    @ExceptionHandler(ResourceNotFoundException.class) // This method specifically catches the custom exception ResourceNotFoundException. This exception is typically thrown from a service or controller method when a requested resource (like a student record by ID) does not exist.
    public ResponseEntity<String> handleResourceNotFoundException(ResourceNotFoundException e) {
        return ResponseEntity.notFound().build();
    }
}

class ResourceNotFoundException extends RuntimeException { // unchecked exception, like a missing database entry
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
