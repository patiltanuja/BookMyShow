package com.exception.booking;

public class InvalidBookingStateException extends com.exceptions.booking.BookingException {
    public InvalidBookingStateException(String message) {
        super(message);
    }
}
