package com.dexter.eventbooking.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "bookings")
public class Booking {
    @Id
    private String id;
    private String eventId;
    private String userEmail;
    private String userId;
    private LocalDateTime bookingDate;
    private String bookingStatus;
    private int numberOfSeats;
    private double totalPrice;

    // --- ADD THESE SETTERS TO FIX YOUR ERRORS ---
    public void setEventId(String eventId) { this.eventId = eventId; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public void setUserId(String userId) { this.userId = userId; }
    public void setBookingDate(LocalDateTime bookingDate) { this.bookingDate = bookingDate; }
    public void setBookingStatus(String bookingStatus) { this.bookingStatus = bookingStatus; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    // Optional: Add getters if you need them later
    public String getId() { return id; }
}