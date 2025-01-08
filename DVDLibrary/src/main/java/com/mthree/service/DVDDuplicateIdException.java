package com.mthree.service;

public class DVDDuplicateIdException extends Exception {
    public DVDDuplicateIdException(String message) {
        super(message);
    }

    public DVDDuplicateIdException(String message, Throwable cause) {
        super(message, cause);
    }
}
