package com.example.studentcrud.exception;

public class studentNotFoundException extends RuntimeException {
    public studentNotFoundException(String message) {
        super(message);
    }
}
