package com.codegnan3;

import java.util.Scanner;

import com.codegnan2.BusService;

public class BusMain {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BusService service = new BusService();

        while (true) {
            System.out.println("\n===== BUS BOOKING SYSTEM =====");
            System.out.println("1. Add Bus");
            System.out.println("2. View Available Buses");
            System.out.println("3. Book Ticket");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. View Booking History");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

            case 1:
                System.out.print("Enter Bus Number: ");
                int number = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Route: ");
                String driver = sc.nextLine();

                System.out.print("Enter Total Seats: ");
                int seats = sc.nextInt();

                service.addBus(number, driver, seats);
                break;

            case 2:
                service.viewAvailableBuses();
                break;

            case 3:
                System.out.print("Enter Bus Number: ");
                int bnum = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Passenger Name: ");
                String pname = sc.nextLine();

                System.out.print("Enter Seat Count: ");
                int scount = sc.nextInt();

                service.bookTicket(bnum, pname, scount);
                break;

            case 4:
                System.out.print("Enter Booking ID: ");
                int bid = sc.nextInt();

                System.out.print("Enter Seats to Cancel: ");
                int cancelCount = sc.nextInt();

                service.cancelTicket(bid, cancelCount);
                break;

            case 5:
                service.viewBookingHistory();
                break;

            case 6:
                System.out.println("Thank you for using Bus Booking System!");
                System.exit(0);
                break;

            default:
                System.out.println("Invalid Choice! Try again.");
            }
        }
    }
}

