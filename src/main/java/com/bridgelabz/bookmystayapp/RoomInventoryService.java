package com.bridgelabz.bookmystayapp;
import java.util.HashMap;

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
//    public String  searchRoom(String room)
//    {
//        for(Map.Entry<String, Room>map: roomHashMap.entrySet())
//        {
//            if(map.getKey().equals(room))
//            {
//               return  map.getValue().toString();
//            }
//        }
//        return "Not Found Room";
//    }
    public String findRoom(String room)
    {
        Room foundRoom=roomHashMap.get(room);
        System.out.println(foundRoom);
       return foundRoom!=null?foundRoom.toString():" Room Not Found";
    }

}
