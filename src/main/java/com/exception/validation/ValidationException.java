package com.exceptions.validation;

import com.exceptions.BookMyShowException;

public class ValidationException extends BookMyShowException {
    public ValidationException(String message) {
        super(message);
    }
}
