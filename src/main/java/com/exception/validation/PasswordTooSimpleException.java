package com.exception.validation;

public class PasswordTooSimpleException extends com.exceptions.validation.ValidationException {
    public PasswordTooSimpleException(String message) {
        super(message);
    }
}
