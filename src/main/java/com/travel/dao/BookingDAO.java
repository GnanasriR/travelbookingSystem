package com.travel.dao;

import java.util.List;
import com.travel.model.Booking;

public interface BookingDAO {
    void addBooking(Booking booking);
    List<Booking> getAllBookings();
    Booking getBookingById(int id);
    void updateBooking(Booking booking);
    void deleteBooking(int id);
}
