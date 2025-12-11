package com.example.hotel;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HotelService {
    private List<Room> rooms = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    public HotelService() {
        // Initialize 5 rooms
        for (int i = 1; i <= 5; i++) {
            rooms.add(new Room(i));
        }
    }

    public void listRooms() {
        System.out.println("Rooms in the hotel:");
        for (Room room : rooms) {
            System.out.println("Room " + room.getRoomNumber() + " - " + 
                (room.isBooked() ? "Booked" : "Available"));
        }
    }

    public void bookRoom(Scanner sc) {
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();
        Customer customer = new Customer(name);

        System.out.print("Enter Room Number to book: ");
        int roomNumber = Integer.parseInt(sc.nextLine());

        Room roomToBook = null;
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                roomToBook = room;
                break;
            }
        }

        if (roomToBook == null) {
            System.out.println("Invalid room number!");
            return;
        }

        if (roomToBook.isBooked()) {
            System.out.println("Room is already booked!");
            return;
        }

        roomToBook.setBooked(true);
        bookings.add(new Booking(roomToBook, customer));
        System.out.println("Room booked successfully!");
    }

    public void vacateRoom(Scanner sc) {
        System.out.print("Enter Room Number to vacate: ");
        int roomNumber = Integer.parseInt(sc.nextLine());

        Room roomToVacate = null;
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                roomToVacate = room;
                break;
            }
        }

        if (roomToVacate == null || !roomToVacate.isBooked()) {
            System.out.println("Room is not currently booked!");
            return;
        }

        roomToVacate.setBooked(false);
        bookings.removeIf(b -> b.getRoom().getRoomNumber() == roomNumber);
        System.out.println("Room vacated successfully!");
    }

    public void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings yet.");
            return;
        }
        System.out.println("Current bookings:");
        for (Booking booking : bookings) {
            System.out.println(booking);
        }
    }
}
