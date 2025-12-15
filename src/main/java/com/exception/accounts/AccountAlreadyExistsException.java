package com.exception.accounts;

public class AccountAlreadyExistsException extends com.exception.accounts.AccountsException {
    public AccountAlreadyExistsException(String message) {
        super(message);
    }
}
