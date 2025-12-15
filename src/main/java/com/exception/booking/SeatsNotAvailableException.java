package com.exception.booking;

public class SeatsNotAvailableException extends com.exceptions.booking.BookingException {
    public SeatsNotAvailableException(String message) {
        super(message);
    }
}
