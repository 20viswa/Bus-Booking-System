package com.codegnan;

public class Booking {
	    private int bookingId;
	    private String passengerName;
	    private Bus bus;
	    private int seats;

	    public Booking(int bookingId, String passengerName, Bus bus, int seats) {
	        this.bookingId = bookingId;
	        this.passengerName = passengerName;
	        this.bus = bus;
	        this.seats = seats;
	    }

	    public Bus getBus() {
	        return bus;
	    }

	    public int getSeats() {
	        return seats;
	    }

	    public String toString() {
	        return "Booking ID: " + bookingId +
	               ", Passenger: " + passengerName +
	               ", Bus Number: " + bus.getBusNumber() +
	               ", Seats: " + seats;
	    }
	}

	

