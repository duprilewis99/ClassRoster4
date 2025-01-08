package com.mthree.service;

public class DVDLibrarayValidationException extends RuntimeException {
    public DVDLibrarayValidationException(String message) {
        super(message);
    }

    public DVDLibrarayValidationException(String message, Throwable cause) {
        super(message,cause);
    }

}
