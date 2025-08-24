package com.example.nhcxintegration.exception;

public class NchxApiErrorException extends RuntimeException {

    public NchxApiErrorException(String message) {
        super(message);
    }

    public NchxApiErrorException(String message, Throwable cause) {
        super(message, cause);
    }
}
