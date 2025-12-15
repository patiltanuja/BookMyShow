package com.exception.validation;

public class InvalidUsernameException extends com.exceptions.validation.ValidationException {
    public InvalidUsernameException(String message) {
        super(message);
    }
}
