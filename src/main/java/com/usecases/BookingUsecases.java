package com.usecases;

import com.dtos.CreateBookingDTO;
import com.exception.booking.InvalidBookingStateException;
import com.exception.booking.SeatsNotAvailableException;
import com.models.Booking;
import com.models.BookingStatus;
import com.models.Customer;
import com.models.ShowSeat;
import com.repositories.interfaces.BookingRepository;
import com.repositories.interfaces.ShowSeatRepository;
import com.services.RefundService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingUsecases {
    private final ShowSeatRepository showSeatRepository;
    private final RefundService refundService;
    private final BookingRepository bookingRepository;

    public BookingUsecases(ShowSeatRepository showSeatRepository, RefundService refundService, BookingRepository bookingRepository) {
        this.showSeatRepository = showSeatRepository;
        this.refundService = refundService;
        this.bookingRepository = bookingRepository;
    }

    public Booking createBooking(Customer customer, CreateBookingDTO details) {
        if (!details.getShow().isShowPending()) {
            throw new SeatsNotAvailableException("The show is no longer accepting bookings");
        }
        Booking booking;
        // todo: acquire some lock
        {
            boolean preOccupied = details
                    .getShowSeats()
                    .stream()
                    .anyMatch(ShowSeat::isOccupied);
            if (preOccupied) {
                throw new SeatsNotAvailableException("Some of the seats are no longer available");
            }
            for (ShowSeat showSeat : details.getShowSeats()) {
                showSeat.setOccupied(true);
                showSeatRepository.save(showSeat);
            }
            booking = new Booking(customer, details.getShow());
            booking.setSeatsBooked(details.getShowSeats());
            bookingRepository.save(booking);
        }
        // todo: release lock
        return booking;
    }

    public Booking cancelBooking(Booking booking) {
        if (!booking.getShow().isShowPending()) {
            throw new InvalidBookingStateException("The show has already started/completed. This booking cannot be cancelled now");
        }
        refundService.refundBooking(booking);
        booking.setStatus(BookingStatus.CANCELLED);
        for (ShowSeat seat : booking.getSeatsBooked()) {
            seat.setOccupied(false);
            showSeatRepository.save(seat);
        }
        bookingRepository.save(booking);
        return booking;
    }

    public List<Booking> listCustomerBookings(Customer customer) {
        return bookingRepository.getBookingsByCustomer(customer);
    }
}
