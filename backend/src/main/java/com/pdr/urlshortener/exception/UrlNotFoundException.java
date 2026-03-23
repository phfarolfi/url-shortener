package com.pdr.urlshortener.exception;

public class UrlNotFoundException extends RuntimeException {
    public UrlNotFoundException(String message) {
        super("Code not found: " + message);
    }
}
