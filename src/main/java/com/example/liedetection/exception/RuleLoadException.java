package com.example.liedetection.exception;

public class RuleLoadException extends LieDetectionException {
    public RuleLoadException(String message) {
        super(message);
    }

    public RuleLoadException(String message, Throwable cause) {
        super(message, cause);
    }
}