package com.nt.exception;

public class TravellerNotFoundException extends RuntimeException {

    public TravellerNotFoundException(String message) {
        super(message);
    }
}
