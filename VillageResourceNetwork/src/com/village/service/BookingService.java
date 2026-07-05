package com.village.service;

import com.village.model.BookingRequest;
import com.village.model.Resource;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookingService {
    private List<BookingRequest> bookings = new ArrayList<>();
    private ResourceService resourceService;
    private int idCounter = 1;

    public BookingService(ResourceService resourceService) {
        this.resourceService = resourceService;
    }

    // Create booking request
    public BookingRequest createBooking(String resourceId, String requesterId,
                                        LocalDate startDate, LocalDate endDate) {
        Resource r = resourceService.getResourceById(resourceId);

        if (r == null) {
            System.out.println("Resource not found!");
            return null;
        }
        if (!r.isAvailable()) {
            System.out.println("Resource not available right now!");
            return null;
        }
        if (r.getOwnerId().equals(requesterId)) {
            System.out.println("You cannot book your own resource!");
            return null;
        }

        String bookingId = "B" + String.format("%03d", idCounter++);
        BookingRequest booking = new BookingRequest(bookingId, resourceId,
                requesterId, startDate, endDate);
        bookings.add(booking);
        System.out.println("Booking request created! ID: " + bookingId);
        return booking;
    }

    // Owner approves booking
    public void approveBooking(String bookingId, String ownerId) {
        BookingRequest booking = getBookingById(bookingId);
        if (booking == null) {
            System.out.println("Booking not found!");
            return;
        }

        Resource r = resourceService.getResourceById(booking.getResourceId());
        if (!r.getOwnerId().equals(ownerId)) {
            System.out.println("Only owner can approve!");
            return;
        }

        booking.setStatus("APPROVED");
        r.setAvailable(false); // mark as unavailable
        System.out.println("Booking " + bookingId + " APPROVED!");
    }

    // Owner rejects booking
    public void rejectBooking(String bookingId, String ownerId) {
        BookingRequest booking = getBookingById(bookingId);
        if (booking == null) {
            System.out.println("Booking not found!");
            return;
        }

        Resource r = resourceService.getResourceById(booking.getResourceId());
        if (!r.getOwnerId().equals(ownerId)) {
            System.out.println("Only owner can reject!");
            return;
        }

        booking.setStatus("REJECTED");
        System.out.println("Booking " + bookingId + " REJECTED!");
    }

    // Return resource
    public void returnResource(String bookingId) {
        BookingRequest booking = getBookingById(bookingId);
        if (booking == null) {
            System.out.println("Booking not found!");
            return;
        }

        booking.setStatus("RETURNED");
        Resource r = resourceService.getResourceById(booking.getResourceId());
        r.setAvailable(true); // mark as available again
        System.out.println("Resource returned! Booking " + bookingId + " closed.");
    }

    // Get bookings by requester
    public List<BookingRequest> getBookingsByRequester(String requesterId) {
        List<BookingRequest> result = new ArrayList<>();
        for (BookingRequest b : bookings) {
            if (b.getRequesterId().equals(requesterId)) result.add(b);
        }
        return result;
    }

    // Get booking by ID
    public BookingRequest getBookingById(String bookingId) {
        for (BookingRequest b : bookings) {
            if (b.getBookingId().equals(bookingId)) return b;
        }
        return null;
    }

    // Get all bookings
    public List<BookingRequest> getAllBookings() {
        return bookings;
    }
}
