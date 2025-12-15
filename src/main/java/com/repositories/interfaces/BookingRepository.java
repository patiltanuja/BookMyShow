package com.repositories.interfaces;

import com.models.Booking;
import com.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> getBookingsByCustomer(Customer customer);

    Booking save(Booking s);
}
