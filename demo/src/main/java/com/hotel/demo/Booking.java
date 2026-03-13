package com.hotel;

import java.time.LocalDate;

public class Booking {

    private Customer customer;
    private Room room;
    private LocalDate bookingDate;

    public Booking() {}

    public Booking(Customer customer, Room room, LocalDate bookingDate) {
        this.customer = customer;
        this.room = room;
        this.bookingDate = bookingDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }
}