package com.dexter.eventbooking.dtos;

import lombok.Data;

@Data
public class BookingDto {
    private String eventId;
    private Integer numberOfSeats;
}