package com.village.model;

import java.time.LocalDate;

public class BookingRequest {
    private String bookingId;
    private String resourceId;
    private String requesterId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;

    public BookingRequest(String bookingId, String resourceId, String requesterId,
                          LocalDate startDate, LocalDate endDate) {
        this.bookingId = bookingId;
        this.resourceId = resourceId;
        this.requesterId = requesterId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = "PENDING";
    }

    public String getBookingId() { return bookingId; }
    public String getResourceId() { return resourceId; }
    public String getRequesterId() { return requesterId; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Booking{id='" + bookingId + "', resource='" + resourceId +
                "', status='" + status + "', from=" + startDate + ", to=" + endDate + "}";
    }
}
