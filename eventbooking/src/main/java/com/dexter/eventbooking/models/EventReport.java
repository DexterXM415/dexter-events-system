package com.dexter.eventbooking.models;

import org.springframework.data.annotation.Id;

public class EventReport {
    
    @Id
    private String id;
    
    private int totalSeatsSold;
    private double totalRevenue;

    // --- GETTERS AND SETTERS ---
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getTotalSeatsSold() {
        return totalSeatsSold;
    }

    public void setTotalSeatsSold(int totalSeatsSold) {
        this.totalSeatsSold = totalSeatsSold;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
}