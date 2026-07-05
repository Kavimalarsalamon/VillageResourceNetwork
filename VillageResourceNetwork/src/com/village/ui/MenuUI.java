package com.village.ui;

import com.village.model.BookingRequest;
import com.village.model.Resource;
import com.village.model.User;
import com.village.service.BookingService;
import com.village.service.ResourceService;
import com.village.service.UserService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class MenuUI {
    private Scanner scanner = new Scanner(System.in);
    private UserService userService = new UserService();
    private ResourceService resourceService = new ResourceService();
    private BookingService bookingService = new BookingService(resourceService);
    private User loggedInUser = null;

    public void start() {
        System.out.println("========================================");
        System.out.println("   VILLAGE RESOURCE SHARING NETWORK    ");
        System.out.println("========================================");

        while (true) {
            if (loggedInUser == null) {
                showLoginMenu();
            } else {
                showMainMenu();
            }
        }
    }

    private void showLoginMenu() {
        System.out.println("\n1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Choose: ");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1" -> registerUser();
            case "2" -> loginUser();
            case "3" -> {
                System.out.println("Goodbye!");
                System.exit(0);
            }
            default -> System.out.println("Invalid choice!");
        }
    }

    private void showMainMenu() {
        System.out.println("\n========================================");
        System.out.println("Welcome, " + loggedInUser.getName() + "!");
        System.out.println("========================================");
        System.out.println("1. Add Resource");
        System.out.println("2. View All Available Resources");
        System.out.println("3. Search Resource by Category");
        System.out.println("4. Book a Resource");
        System.out.println("5. My Bookings");
        System.out.println("6. Approve / Reject Booking");
        System.out.println("7. Return Resource");
        System.out.println("8. Logout");
        System.out.print("Choose: ");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1" -> addResource();
            case "2" -> viewAvailableResources();
            case "3" -> searchByCategory();
            case "4" -> bookResource();
            case "5" -> myBookings();
            case "6" -> approveRejectBooking();
            case "7" -> returnResource();
            case "8" -> {
                loggedInUser = null;
                System.out.println("Logged out successfully!");
            }
            default -> System.out.println("Invalid choice!");
        }
    }

    private void registerUser() {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Village: ");
        String village = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        userService.register(name, village, phone, password);
    }

    private void loginUser() {
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        loggedInUser = userService.login(phone, password);
    }

    private void addResource() {
        System.out.print("Resource Name: ");
        String name = scanner.nextLine();
        System.out.print("Category (Vehicle/Equipment/Seeds/Tools): ");
        String category = scanner.nextLine();
        System.out.print("Condition (Good/Fair/Poor): ");
        String condition = scanner.nextLine();
        resourceService.addResource(name, category, loggedInUser.getUserId(), condition);
    }

    private void viewAvailableResources() {
        List<Resource> list = resourceService.getAvailableResources();
        if (list.isEmpty()) {
            System.out.println("No resources available!");
            return;
        }
        System.out.println("\n--- Available Resources ---");
        for (Resource r : list) {
            System.out.println("[" + r.getResourceId() + "] " + r.getName() +
                    " | " + r.getCategory() + " | " + r.getCondition());
        }
    }

    private void searchByCategory() {
        System.out.print("Enter Category: ");
        String category = scanner.nextLine();
        List<Resource> list = resourceService.searchByCategory(category);
        if (list.isEmpty()) {
            System.out.println("No resources found!");
            return;
        }
        System.out.println("\n--- Search Results ---");
        for (Resource r : list) {
            System.out.println("[" + r.getResourceId() + "] " + r.getName() +
                    " | " + r.getCondition());
        }
    }

    private void bookResource() {
        viewAvailableResources();
        System.out.print("Enter Resource ID to book: ");
        String resourceId = scanner.nextLine();
        System.out.print("Start Date (YYYY-MM-DD): ");
        LocalDate startDate = LocalDate.parse(scanner.nextLine());
        System.out.print("End Date (YYYY-MM-DD): ");
        LocalDate endDate = LocalDate.parse(scanner.nextLine());
        bookingService.createBooking(resourceId, loggedInUser.getUserId(), startDate, endDate);
    }

    private void myBookings() {
        List<BookingRequest> list = bookingService.getBookingsByRequester(loggedInUser.getUserId());
        if (list.isEmpty()) {
            System.out.println("No bookings found!");
            return;
        }
        System.out.println("\n--- My Bookings ---");
        for (BookingRequest b : list) {
            System.out.println("[" + b.getBookingId() + "] Resource: " + b.getResourceId() +
                    " | Status: " + b.getStatus() +
                    " | " + b.getStartDate() + " to " + b.getEndDate());
        }
    }

    private void approveRejectBooking() {
        System.out.println("\n--- Pending Bookings for Your Resources ---");
        boolean found = false;
        for (BookingRequest b : bookingService.getAllBookings()) {
            Resource r = resourceService.getResourceById(b.getResourceId());
            if (r.getOwnerId().equals(loggedInUser.getUserId())
                    && b.getStatus().equals("PENDING")) {
                System.out.println("[" + b.getBookingId() + "] Resource: " + r.getName() +
                        " | Requester: " + b.getRequesterId() +
                        " | " + b.getStartDate() + " to " + b.getEndDate());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No pending bookings!");
            return;
        }
        System.out.print("Enter Booking ID: ");
        String bookingId = scanner.nextLine();
        System.out.print("Approve or Reject? (A/R): ");
        String action = scanner.nextLine();

        if (action.equalsIgnoreCase("A")) {
            bookingService.approveBooking(bookingId, loggedInUser.getUserId());
        } else if (action.equalsIgnoreCase("R")) {
            bookingService.rejectBooking(bookingId, loggedInUser.getUserId());
        } else {
            System.out.println("Invalid action!");
        }
    }

    private void returnResource() {
        List<BookingRequest> list = bookingService.getBookingsByRequester(loggedInUser.getUserId());
        System.out.println("\n--- Your Approved Bookings ---");
        boolean found = false;
        for (BookingRequest b : list) {
            if (b.getStatus().equals("APPROVED")) {
                System.out.println("[" + b.getBookingId() + "] Resource: " +
                        b.getResourceId() + " | " + b.getStartDate() + " to " + b.getEndDate());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No approved bookings to return!");
            return;
        }
        System.out.print("Enter Booking ID to return: ");
        String bookingId = scanner.nextLine();
        bookingService.returnResource(bookingId);
    }
}