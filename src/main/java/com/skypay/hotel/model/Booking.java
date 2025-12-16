package com.skypay.hotel.model;

import java.time.LocalDate;

public class Booking {

    private final int userId;
    private final int roomNumber;
    private final RoomType roomType;
    private final int pricePerNight;
    private final LocalDate checkIn;
    private final LocalDate checkOut;
    private final int totalPrice;

    public Booking(int userId,
                   int roomNumber,
                   RoomType roomType,
                   int pricePerNight,
                   LocalDate checkIn,
                   LocalDate checkOut,
                   int totalPrice) {

        this.userId = userId;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalPrice = totalPrice;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "userId=" + userId +
                ", roomNumber=" + roomNumber +
                ", roomType=" + roomType +
                ", pricePerNight=" + pricePerNight +
                ", checkIn=" + checkIn +
                ", checkOut=" + checkOut +
                ", totalPrice=" + totalPrice +
                '}';
    }
}
