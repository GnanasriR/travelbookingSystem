package com.travel.model;

import java.sql.Date;

public class Booking {
    private int bookingId;
    private String customerName;
    private String destination;
    private Date travelDate;
    private double packagePrice;

    public Booking() {}

    public Booking(int bookingId, String customerName, String destination, Date travelDate, double packagePrice) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.destination = destination;
        this.travelDate = travelDate;
        this.packagePrice = packagePrice;
    }

    // Getters & Setters
    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public Date getTravelDate() { return travelDate; }
    public void setTravelDate(Date travelDate) { this.travelDate = travelDate; }

    public double getPackagePrice() { return packagePrice; }
    public void setPackagePrice(double packagePrice) { this.packagePrice = packagePrice; }
}
