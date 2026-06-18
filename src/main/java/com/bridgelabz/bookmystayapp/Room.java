package com.bridgelabz.bookmystayapp;

public class Room {
    private int roomCount;
    private double pricePerNight;
    public Room(int roomCount,double pricePerNight)
    {
        this.roomCount=roomCount;
        this.pricePerNight=pricePerNight;
    }
    public int getRoomCount() {
        return roomCount;
    }

    public void setRoomCount(int roomCount) {
        this.roomCount = roomCount;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }
    @Override
    public String toString()
    {
        return "Room :{" +
                "roomCount = "+roomCount+" , "+
                "price per night = "+pricePerNight+
                "}";
    }
}
