package com.gler.assignment.exceptions;

public class UpstreamApiUnreachableException extends RuntimeException {
    public UpstreamApiUnreachableException(String message, Throwable cause) {
        super(message, cause);
    }
}