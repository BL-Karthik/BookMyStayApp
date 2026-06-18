package com.bridgelabz.bookmystayapp;

public class ValidationService {

    public static int validateRoomCount(int count)
    {
        if(count<0)
         throw new IllegalArgumentException("count should be greater than 0");
        return count;
    }
    public static double validateRoomPricePerNight(double pricePerNight)
    {
         if(pricePerNight<999)
             throw new IllegalArgumentException("price should be greater than 1000");
         return pricePerNight;
    }
    public static String validateRoomType(String roomType)
    {
        if(!roomType.matches("^[A-Za-z ]+$")||roomType.equals(" "))
        {
            throw new IllegalArgumentException("room type is invalid ");
        }
        return roomType;


    }
}
