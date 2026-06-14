package com.dexter.eventbooking.controllers;

import com.dexter.eventbooking.dtos.BookingDto;
import com.dexter.eventbooking.models.Booking;
import com.dexter.eventbooking.services.BookingService;
import com.dexter.eventbooking.repositories.BookingRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// NEW: Required imports for CORS configuration
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
// NEW: This explicitly allows your React frontend to send DELETE requests!
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class BookingController {
    
    private final BookingService bookingService;
    private final BookingRepository bookingRepository;

    public BookingController(BookingService bookingService, BookingRepository bookingRepository) {
        this.bookingService = bookingService;
        this.bookingRepository = bookingRepository;
    }

    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody BookingDto bookingDto) {
        try {
            Booking booking = bookingService.createBooking(bookingDto);
            return ResponseEntity.ok(booking);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/user-bookings/{userId}")
    public ResponseEntity<?> getUserBookings(@PathVariable String userId) {
        return ResponseEntity.ok(bookingRepository.findByUserId(userId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancelBooking(@PathVariable String id) {
        bookingRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}