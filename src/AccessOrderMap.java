import java.util.LinkedHashMap;
import java.util.Map;

public class AccessOrderMap extends LinkedHashMap {
    private final int capacity;

    public AccessOrderMap(int capacity) {
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }

    @Override
    public boolean removeEldestEntry(Map.Entry eldest) {
        return size() > capacity;
    }

    public static void main(String[] args) {
        //Access order for LRU in LinkedHashMap
        AccessOrderMap lruCache = new AccessOrderMap(4);
        lruCache.put("1", new Student("1", "John", "Wells", "English"));
        lruCache.put("2", new Student("2", "Zina", "Wells", "French"));
        lruCache.put("3", new Student("3", "David", "Winston", "German"));
        lruCache.put("4", new Student("4", "Antonio", "Lopez", "Swahili"));
        Student s3 = (Student) lruCache.get("3");//This makes David last because is the recent person accessed
        //After exceeding the capacity needed then it drops some
        lruCache.put("5", new Student("5", "Alan", "Cornworth", "English"));
        printMap(lruCache);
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

class Student {
    String studentId;
    String firstName;
    String lastName;
    String language;

    public Student(String studentId, String firstName, String lastName, String language) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.language = language;
    }

}

