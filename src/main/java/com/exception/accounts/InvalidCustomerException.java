package com.exception.accounts;

public class InvalidCustomerException extends AccountsException {
    public InvalidCustomerException(String message) {
        super(message);
    }
}
