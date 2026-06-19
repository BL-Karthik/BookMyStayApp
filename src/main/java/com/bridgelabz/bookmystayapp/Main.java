package com.bridgelabz.bookmystayapp;
import java.util.Scanner;

public class Main {

    public static void main(String[] args)
    {
        Scanner scanner =new Scanner(System.in);
        RoomInventoryService roomInventory=new RoomInventoryService();
        String roomType="";
        int roomCount=0;
        double pricePerNight=0.0;
        while (true) {
             try {
                 System.out.println("enter the room Type");
                  roomType = ValidationService.validateRoomType(scanner.nextLine());
                 System.out.println("enter the room count");
                  roomCount = ValidationService.validateRoomCount(Integer.parseInt(scanner.nextLine()));
                 System.out.println("enter the price per night");
                  pricePerNight = ValidationService.validateRoomPricePerNight(Double.parseDouble(scanner.nextLine()));
             }
             catch(Exception exception)
             {
                  System.out.println(exception.getMessage());
                  continue;
             }
                roomInventory.addRoom(roomType, new Room(roomCount,pricePerNight));
                System.out.println("To Continue enter Yes / To exit enter No");
                String isFlag = scanner.nextLine().toLowerCase();
                if (isFlag.equals("no"))
                    break;
        }
        System.out.println(roomInventory.display());
        System.out.println("enter the room to search");
        String searchRoom=scanner.nextLine();
        System.out.println(roomInventory.findRoom(searchRoom));


    }
}
