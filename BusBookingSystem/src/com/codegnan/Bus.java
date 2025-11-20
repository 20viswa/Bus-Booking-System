package com.codegnan;

public class Bus {
	private int busNumber;
	private String route;
	private int totalSeats;
	private int availableSeats;
	private double ticketPrice;
	public Bus(int busNumber, String route, int totalSeats, int availableSeats, double ticketPrice) {
		super();
		this.busNumber = busNumber;
		this.route = route;
		this.totalSeats = totalSeats;
		this.availableSeats = availableSeats;
		this.ticketPrice = ticketPrice;
	}
	public int getBusNumber() {
		return busNumber;
	}
	public void setBusNumber(int busNumber) {
		this.busNumber = busNumber;
	}
	public String getRoute() {
		return route;
	}
	public void setRoute(String route) {
		this.route = route;
	}
	public int getTotalSeats() {
		return totalSeats;
	}
	public void setTotalSeats(int totalSeats) {
		this.totalSeats = totalSeats;
	}
	public int getAvailableSeats() {
		return availableSeats;
	}
	public void setAvailableSeats(int availableSeats) {
		this.availableSeats = availableSeats;
	}
	public double getTicketPrice() {
		return ticketPrice;
	}
	public boolean bookSeats(int count) {
        if (availableSeats >= count) {
            availableSeats -= count;
            return true;
        }
        return false;
    }
	public void cancelSeats(int count) {
        availableSeats += count;
    }
	@Override
	public String toString() {
		return "Bus [busNumber=" + busNumber + ", route=" + route + ", totalSeats=" + totalSeats + ", availableSeats="
				+ availableSeats + ", ticketPrice=" + ticketPrice + "]";
	}
	
}
