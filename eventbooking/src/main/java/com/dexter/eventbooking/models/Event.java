package com.dexter.eventbooking.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Document(collection = "events")
public class Event {

    @Id
    private String id;
    
    private String title;
    private String description;
    private String category;
    private String venue;
    
    private LocalDateTime eventDate;
    private Double price;
    private Integer capacity;
    private Integer seatsAvailable;
    private String status; // e.g., "UPCOMING", "ONGOING", "COMPLETED", "CANCELLED"
    
    private LocalDateTime createdAt;
}