package com.dexter.eventbooking.repositories;

import com.dexter.eventbooking.models.Booking;
import com.dexter.eventbooking.models.EventReport; 
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Aggregation; 
import java.util.List;

public interface BookingRepository extends MongoRepository<Booking, String> {
    
    // This custom query allows us to easily fetch all bookings made by a specific user ID
    List<Booking> findByUserId(String userId);

    // NEW: This allows React to find tickets specifically by the logged-in user's email
    List<Booking> findByUserEmail(String userEmail);

    // Aggregation query to calculate total revenue and seats sold per event
    @Aggregation(pipeline = {
        "{ '$group': { '_id': '$eventId', 'totalSeatsSold': { '$sum': '$numberOfSeats' }, 'totalRevenue': { '$sum': '$totalPrice' } } }"
    })
    List<EventReport> generateRevenueReport();
}