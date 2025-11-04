package com.example.liedetection.exception;

public class LieDetectionException extends RuntimeException {
    public LieDetectionException(String message) {
        super(message);
    }

    public LieDetectionException(String message, Throwable cause) {
        super(message, cause);
    }
}

