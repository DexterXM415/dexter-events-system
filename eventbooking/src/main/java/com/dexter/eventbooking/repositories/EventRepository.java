package com.dexter.eventbooking.repositories;

import com.dexter.eventbooking.models.Event;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EventRepository extends MongoRepository<Event, String> {
    // We will add custom queries here later if we need to filter by category or status
}