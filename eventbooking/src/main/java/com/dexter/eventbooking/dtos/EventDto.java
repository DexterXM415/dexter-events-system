package com.dexter.eventbooking.dtos;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EventDto {
    private String title;
    private String description;
    private String category;
    private String venue;
    private LocalDateTime eventDate;
    private Double price;
    private Integer capacity;
}