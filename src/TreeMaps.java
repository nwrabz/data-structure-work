import java.util.Map;
import java.util.TreeMap;

public class TreeMaps {
    public static void main(String[] args) {
        //#####-----TreeMap  is like LinkedHashMap but ordering key automatically in ascending order only1
        TreeMap<String, String> treeMap_1 = new TreeMap<>();
        treeMap_1.put("John Wells", "USA");
        treeMap_1.put("Zina Wells", "Germany");
        treeMap_1.put("David Washington", "UK");
        treeMap_1.put("Antonio Lopez", "Mexico");
        treeMap_1.put("Alen Corn worth", "Canada");
        printTree(treeMap_1);

        //------------------TreeMap but customized
        TreeMap<String, String> treeMap_2 = new TreeMap<>(new LastNameComparator());
        treeMap_2.put("John Wells", "USA");
        treeMap_2.put("Zina Wells", "Germany");
        treeMap_2.put("David Washington", "UK");
        treeMap_2.put("Antonio Lopez", "Mexico");
        treeMap_2.put("Alen Corn worth", "Canada");
        printTree(treeMap_2);
        System.out.println(treeMap_2.get(treeMap_2.firstKey()));
        //firstKey lastKey higherKey lowerKey
    }



    public static void printTree(TreeMap map) {
        int i = 1;
        System.out.println("\nREGISTERED STUDENTS\n");
        for (Object entryObject : map.entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            System.out.println(i + " ID: " + entry.getKey() + ", Name: " + entry.getValue());
            i += 1;
        }
        System.out.println();
    }
}
