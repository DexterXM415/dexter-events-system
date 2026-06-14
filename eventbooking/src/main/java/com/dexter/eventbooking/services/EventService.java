package com.dexter.eventbooking.services;

import com.dexter.eventbooking.dtos.EventDto;
import com.dexter.eventbooking.models.Event;
import com.dexter.eventbooking.repositories.EventRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public Event createEvent(EventDto eventDto) {
        Event newEvent = new Event();
        
        newEvent.setTitle(eventDto.getTitle());
        newEvent.setDescription(eventDto.getDescription());
        newEvent.setCategory(eventDto.getCategory());
        newEvent.setVenue(eventDto.getVenue());
        newEvent.setEventDate(eventDto.getEventDate());
        newEvent.setPrice(eventDto.getPrice());
        
        // When an event is first created, all seats are available
        newEvent.setCapacity(eventDto.getCapacity());
        newEvent.setSeatsAvailable(eventDto.getCapacity()); 
        
        newEvent.setStatus("UPCOMING");
        newEvent.setCreatedAt(LocalDateTime.now());

        return eventRepository.save(newEvent);
    }

    // Fetch all events from the database
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }
}