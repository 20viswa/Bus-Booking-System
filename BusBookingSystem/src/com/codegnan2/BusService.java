package com.codegnan2;

import java.util.HashMap;

import com.codegnan.Booking;
import com.codegnan.Bus;

public class BusService {

	    HashMap<Integer, Bus> buses = new HashMap<Integer, Bus>();
	    HashMap<Integer, Booking> bookings = new HashMap<Integer, Booking>();
	    int bookingId = 1;
	    public void addBus(int busNumber, String driverName, int totalSeats) {
	        if (!buses.containsKey(busNumber)) {
	            Bus bus = new Bus(busNumber, driverName, totalSeats, totalSeats, totalSeats);
	            buses.put(busNumber, bus);
	            System.out.println("Bus Added Successfully...");
	        } else {
	            System.out.println("Bus Number Already Exists...");
	        }
	    }
	    public void viewAvailableBuses() {
	        if (buses.isEmpty()) {
	            System.out.println("No buses available.");
	        } else {
	            for (Bus bus : buses.values()) {
	                System.out.println(bus);
	            }
	        }
	    }
	    public void bookTicket(int busNumber, String passengerName, int seatCount) {

	        if (buses.containsKey(busNumber)) {
	            Bus bus = buses.get(busNumber);

	            if (bus.bookSeats(seatCount)) {

	                Booking booking = new Booking(bookingId, passengerName, bus, seatCount);
	                bookings.put(bookingId, booking);

	                System.out.println("Ticket Booked Successfully...");
	                System.out.println(booking);
	                bookingId++;

	            } else {
	                System.out.println("Not enough seats available...");
	            }

	        } else {
	            System.out.println("Invalid Bus Number...");
	        }
	    }
	    public void cancelTicket(int bookingID, int seatCount) {

	        if (bookings.containsKey(bookingID)) {
	            Booking booking = bookings.get(bookingID);

	            if (booking.getSeats() >= seatCount) {

	                booking.getBus().cancelSeats(seatCount);
	                System.out.println("Ticket Cancelled Successfully...");
	            } else {
	                System.out.println("You booked fewer seats than requested to cancel...");
	            }

	        } else {
	            System.out.println("Invalid Booking ID...");
	        }
	    }
	    public void viewBookingHistory() {

	        if (bookings.isEmpty()) {
	            System.out.println("No bookings yet.");
	        } else {
	            for (Booking booking : bookings.values()) {
	                System.out.println(booking);
	            }
	        }
	    }
}
