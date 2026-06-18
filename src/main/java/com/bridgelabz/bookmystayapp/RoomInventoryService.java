package com.bridgelabz.bookmystayapp;
import java.util.HashMap;
import java.util.Map;

public class RoomInventoryService {
    private HashMap<String,Room>roomHashMap=new HashMap<>();
    public void addRoom(String roomType,Room room)
    {
        if(roomHashMap.containsKey(roomType))
        {
          roomHashMap.replace(roomType,room);
        }
        else
        roomHashMap.put(roomType,room);
    }
    public HashMap<String,Room> display()
    {
        return roomHashMap;
    }

}
