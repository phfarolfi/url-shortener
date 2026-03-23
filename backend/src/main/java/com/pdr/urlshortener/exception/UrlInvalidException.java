package com.pdr.urlshortener.exception;

public class UrlInvalidException extends RuntimeException {
    public UrlInvalidException(String message) {
        super(message);
    }
}
