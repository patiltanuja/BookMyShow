package com.exception.validation;

public class UsernameTakenException extends com.exceptions.validation.ValidationException {
    public UsernameTakenException(String message) {
        super(message);
    }
}
