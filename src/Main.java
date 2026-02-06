import java.io.*;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {

        LinkedList<String> clues = new LinkedList<>();
        clues.add("First Party");
        clues.add("Second party");
        clues.add("Forth party");
        clues.add("Joking");
        clues.set(2, "Third party");
        clues.remove(3);
        String get = clues.get(0);
        System.out.println(get);


        LinkedList<String > receipt = new LinkedList<>();
        receipt.addFirst("Millet");
        receipt.addLast("Meat");
        receipt.add(1, "Water");

    }
}