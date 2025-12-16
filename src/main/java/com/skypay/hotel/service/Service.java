package com.skypay.hotel.service;

import com.skypay.hotel.model.Booking;
import com.skypay.hotel.model.Room;
import com.skypay.hotel.model.RoomType;
import com.skypay.hotel.model.User;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class Service {

    private final ArrayList<Room> rooms = new ArrayList<>();
    private final ArrayList<User> users = new ArrayList<>();
    private final ArrayList<Booking> bookings = new ArrayList<>();



    public void setUser(int userId, int balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Balance must be positive");
        }

        if (findUser(userId) == null) {
            users.add(new User(userId, balance));
        }
    }

    public void printAllUsers() {
        for (int i = users.size() - 1; i >= 0; i--) {
            System.out.println(users.get(i));
        }
    }


    public void setRoom(int roomNumber, RoomType roomType, int roomPricePerNight) {
        if (roomPricePerNight <= 0) {
            throw new IllegalArgumentException("Invalid room price");
        }

        Room room = findRoom(roomNumber);
        if (room == null) {
            rooms.add(new Room(roomNumber, roomType, roomPricePerNight));
        } else {
            // does NOT affect previous bookings (booking stores snapshot)
            room.setType(roomType);
            room.setPricePerNight(roomPricePerNight);
        }
    }


    public void bookRoom(int userId, int roomNumber,
                         LocalDate checkIn, LocalDate checkOut) {

        if (checkIn == null || checkOut == null) {
            throw new IllegalArgumentException("Dates must not be null");
        }

        if (!checkIn.isBefore(checkOut)) {
            throw new IllegalArgumentException("Invalid booking dates");
        }

        User user = findUser(userId);
        Room room = findRoom(roomNumber);

        if (user == null || room == null) {
            throw new IllegalArgumentException("User or Room not found");
        }

        if (!isRoomAvailable(roomNumber, checkIn, checkOut)) {
            throw new IllegalStateException("Room not available");
        }

        int nights = calculateNights(checkIn, checkOut);
        int totalPrice = nights * room.getPricePerNight();

        user.debit(totalPrice);

        bookings.add(new Booking(
                userId,
                roomNumber,
                room.getType(),
                room.getPricePerNight(),
                checkIn,
                checkOut,
                totalPrice
        ));
    }



    public void printAll() {
        for (int i = rooms.size() - 1; i >= 0; i--) {
            System.out.println(rooms.get(i));
        }

        for (int i = bookings.size() - 1; i >= 0; i--) {
            System.out.println(bookings.get(i));
        }
    }


    private User findUser(int id) {
        for (User user : users) {
            if (user.getId() == id) return user;
        }
        return null;
    }

    private Room findRoom(int number) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == number) return room;
        }
        return null;
    }

    private boolean isRoomAvailable(int roomNumber,
                                    LocalDate checkIn,
                                    LocalDate checkOut) {

        for (Booking booking : bookings) {
            if (booking.getRoomNumber() == roomNumber) {
                if (datesOverlap(
                        checkIn, checkOut,
                        booking.getCheckIn(), booking.getCheckOut())) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Overlap rule:
     * (start1 < end2) && (end1 > start2)
     */
    private boolean datesOverlap(LocalDate start1, LocalDate end1,
                                 LocalDate start2, LocalDate end2) {
        return start1.isBefore(end2) && end1.isAfter(start2);
    }

    private int calculateNights(LocalDate checkIn, LocalDate checkOut) {
        return (int) ChronoUnit.DAYS.between(checkIn, checkOut);
    }
}
