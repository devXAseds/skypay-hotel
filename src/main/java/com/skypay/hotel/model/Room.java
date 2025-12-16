package com.skypay.hotel.model;

public class Room {
    private final int roomNumber;
    private RoomType type;
    private int pricePerNight;

    public Room(int roomNumber, RoomType type, int pricePerNight) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.pricePerNight = pricePerNight;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public int getPricePerNight() {
        return pricePerNight;
    }

    public void setType(RoomType roomType){
        this.type = roomType ;
    }

    public void setPricePerNight(int price) {
        this.pricePerNight = price;
    }

    @Override
    public String toString() {
        return "Room{number=" + roomNumber +
                ", type=" + type +
                ", pricePerNight=" + pricePerNight + "}";
    }

    public RoomType getType() {
        return type;
    }
}
