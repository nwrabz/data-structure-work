import java.io.FileInputStream;

public class SinglyLinkedList {

    Node head;

    public SinglyLinkedList() {
        this.head = null;
    }

    void addFirstCustomer(String name, String details) {
        head = new Node(name, details);
    }

    void addCustomer(String name, String details){
        Node newNode = new Node(name, details);
        if (head == null) head = newNode;
        else {
            Node current = head;
            while (current.next != null)
                current = current.next;
            current.next = newNode;
        }
    }
    void addVIPCustomer(String name, String details){
        Node newNode = new Node(name, details);
        newNode.next = head;
        head = newNode;
    }
    void removeCustomer(String name){
        if (head == null) return;
        if (head.next.name.equals(name)){
            head = head.next;
            return;
        }
        Node current = head;
        while (current.next != null && !current.next.name.equals(name))
            current = current.next;
        if (current.next != null)
            current.next = current.next.next;
    }
    void updateCustomer(String name, String newDetails){
        Node current = head;
        while (current.next != null){
            if (current.next.name.equals(name)){
                current.details = newDetails;
                return;
            }
            current = current.next;
        }
    }

    public static void main(String[] args) {
        SinglyLinkedList waitList = new SinglyLinkedList();
        waitList.addFirstCustomer("Alice", "Party of 2");
        waitList.addCustomer("Bob", "Party of 3");
        waitList.addCustomer("Smitha", "Party of 4");
        waitList.removeCustomer("Bob");
        waitList.updateCustomer("Smitha", "Reservation for 4");
        waitList.addVIPCustomer("Rooney", "Reserve 2");
        waitList.addVIPCustomer("Roon", "Reserve 6");
        System.out.println(waitList);
    }

}

class Node {
    String name;
    String details;
    Node next;

    public Node(String name, String details) {
        this.name = name;
        this.details = details;
        this.next = null;
    }
}


