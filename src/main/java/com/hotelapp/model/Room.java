package com.hotelapp.model;

import com.hotelapp.Main;

public class Room {
    //     RoomﾠroomNumber, roomType, pricePerNight, isAvailable
    private int roomNumber;
    private RoomType roomType;
    private double pricePerNight;
    private boolean isAvailable;

    public Room(int roomNumber, RoomType roomType, double pricePerNight, boolean isAvailable) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.isAvailable = isAvailable;
    }

    public boolean checkAvailability() {
        return isAvailable;
    }

    public void markAsOccupied() {
        isAvailable = false;
    }

    public void markAsAvailable() {
        isAvailable = true;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void displayRoomInfo() {
        System.out.println("Room number: " + roomNumber);
        System.out.println("Room type: " + roomType);
        System.out.println("Price per night: " + pricePerNight);
        System.out.println("Available: " + isAvailable);
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }
}
