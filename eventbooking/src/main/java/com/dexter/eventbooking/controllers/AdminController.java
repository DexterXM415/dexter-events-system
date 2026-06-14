package com.dexter.eventbooking.controllers; // <-- Added 's' here

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.dexter.eventbooking.repositories.BookingRepository; // <-- Changed to 'repositories'
import com.dexter.eventbooking.models.EventReport;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

  private final BookingRepository bookingRepository;

    public AdminController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }
    @GetMapping("/reports/revenue")
    public List<EventReport> getRevenueReport() {
        return bookingRepository.generateRevenueReport();
    }
}