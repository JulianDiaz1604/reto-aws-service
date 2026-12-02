package com.pragma.powerup.retoawsservice.infrastructure.exceptionhandler;

public enum ExceptionResponse {
    PERSON_NOT_FOUND("No person was found with that identification number"),
    PERSON_ALREADY_EXISTS("There is already a person with that identification number");

    private final String message;

    ExceptionResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return this.message;
    }
}
