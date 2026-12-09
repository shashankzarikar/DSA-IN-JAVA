// You are given a list of tickets where each ticket contains a departure city and an arrival city.
// Each ticket is represented as:
// Source → Destination
// Your task is to find the starting city and print the complete itinerary in the correct order.

import java.util.HashMap;
import java.util.HashSet;

public class ItineraryTickets {

    public static String findStart(HashMap<String,String> hmap){
        
        HashSet<String> to = new HashSet<>();

        for(String key : hmap.keySet()){
            to.add(hmap.get(key));
        }

        for(String key : hmap.keySet()){
            if(!to.contains(key)){
                return key;
            }
        }
        return null;
    }
    public static void main(String args[]) {
        HashMap<String, String> tickets = new HashMap<>();
        tickets.put("Chennai", "Bengaluru");
        tickets.put("Mumbai", "Delhi");
        tickets.put("Goa", "Chennai");
        tickets.put("Delhi", "Goa");

        String start=findStart(tickets);

        while(tickets.containsKey(start)){
            System.out.print(start+"-->");
            start=tickets.get(start);
        }
        System.out.print(start);
    }
}
