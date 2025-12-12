package com.example.hotel;
import java.sql.Connection;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        // TEST DATABASE CONNECTION
        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            System.out.println("✅ Connected to MySQL successfully!");
        } else {
            System.out.println("❌ Connection Failed!");
        }

        Scanner sc = new Scanner(System.in);
        HotelService hotel = new HotelService();
        int choice;

        while (true) {
            System.out.println("\n===== HOTEL BOOKING SYSTEM =====");
            System.out.println("1. List Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Vacate Room");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    hotel.listRooms();
                    break;
                case 2:
                    hotel.bookRoom(sc);
                    break;
                case 3:
                    hotel.vacateRoom(sc);
                    break;
                case 4:
                    hotel.viewBookings();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

