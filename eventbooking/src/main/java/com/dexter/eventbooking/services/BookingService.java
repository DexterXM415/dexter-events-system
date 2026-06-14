package com.dexter.eventbooking.services;

import com.dexter.eventbooking.dtos.BookingDto;
import com.dexter.eventbooking.models.Booking;
import com.dexter.eventbooking.models.Event;
import com.dexter.eventbooking.models.User;
import com.dexter.eventbooking.repositories.BookingRepository;
import com.dexter.eventbooking.repositories.EventRepository;
import com.dexter.eventbooking.repositories.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    public BookingService(BookingRepository bookingRepository, EventRepository eventRepository, UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
    }

    public Booking createBooking(BookingDto bookingDto) {
        // 1. Ask Spring Security for the email inside the current user's JWT token
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        // 2. Find the event they are trying to book
        Event event = eventRepository.findById(bookingDto.getEventId())
                .orElseThrow(() -> new RuntimeException("Event not found!"));

        // 3. Business Rule: Check if there are enough seats left
        if (event.getSeatsAvailable() < bookingDto.getNumberOfSeats()) {
            throw new RuntimeException("Not enough seats available for this event!");
        }

        // 4. Create the booking receipt
        Booking booking = new Booking();
        booking.setUserId(user.getId());
        booking.setEventId(event.getId());
        booking.setNumberOfSeats(bookingDto.getNumberOfSeats());
        booking.setBookingDate(LocalDateTime.now());
        booking.setTotalPrice(event.getPrice() * bookingDto.getNumberOfSeats()); // Auto-calculate price
        booking.setBookingStatus("CONFIRMED");

        // 5. Deduct the booked seats from the event and update it in the database
        event.setSeatsAvailable(event.getSeatsAvailable() - bookingDto.getNumberOfSeats());
        eventRepository.save(event);

        // 6. Save the final booking
        return bookingRepository.save(booking);
    }

    // A feature to let users view their booking history
    public List<Booking> getMyBookings() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found!"));
        
        return bookingRepository.findByUserId(user.getId());
    }
}