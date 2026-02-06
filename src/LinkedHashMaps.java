import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMaps {
    public static void main(String[] args) {

        LinkedHashMap linkedHashMap = new LinkedHashMap<>();//Insertion order

        linkedHashMap.put("L1231", "John Wells");
        linkedHashMap.put("Y1234", "Lori Wells");
        linkedHashMap.put("kL1236", "David Winston");
        linkedHashMap.put("FF1237", "John Smith");
        linkedHashMap.put("BJ230", "Alen Corn worth");
        linkedHashMap.putLast("BJK230", "Alen Corn worth");
        linkedHashMap.putFirst("CJK230", "Alen Corn worth");

        printMap(linkedHashMap);
        Map.Entry firstEntry = linkedHashMap.firstEntry();
        Map.Entry lastEntry = linkedHashMap.lastEntry();
        String personRemoved = (String) linkedHashMap.remove(firstEntry.getKey());
        printMap(linkedHashMap);
    }

    public static void printMap(LinkedHashMap map) {
        int i = 1;
        System.out.println("\nTHE WAITLIST\n");
        for (Object entryObject : map.entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            System.out.println(i + "ID: " + entry.getKey() + ", Name: " + entry.getValue());
            i += 1;
        }
    }
}
