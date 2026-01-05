package com.codegnan.exceptions;

/**
 * Custom exception when Cadet is not found
 */
public class CadetNotFoundException extends Exception {

    public CadetNotFoundException(String message) {
        super(message);
    }
}