import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapIteration {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();

        map.put("L1231", "John Wells");
        map.put("Y1234", "Lori Wells");
        map.put("kL1236", "David Winston");
        map.put("FF1237", "John Smith");
        map.put("BJ230", "Alen Corn worth");

        System.out.println();

        //For KeySet iteration //For small maps cz of get() mainly provides access to the keys
        Set<String> keys = map.keySet(); //Turning the keys into set to avoid duplicates
        for (String key : keys) {
            String value = map.get(key);
            System.out.println("ID: " + key + ", NAME: " + value);
        }


        //For entrySet iteration for large dataset  //Mainly provides access to the keys and value
        Set<Map.Entry<String, String>> entries = map.entrySet();
        for (Object entry : entries) {
            Map.Entry mapEntry = (Map.Entry) entry;
            Object key = mapEntry.getKey();
            Object value = mapEntry.getValue();
            System.out.println("ID: " + key + ", NAME: " + value);
        }


    }
}
