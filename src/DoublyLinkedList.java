public class DoublyLinkedList {
    private static class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    Node head;
    Node tail;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
    }

    void addFront(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    //Or-----------------
    void addAtBeginning(Node head, int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        if (head != null) {
            head.prev = newNode;
        }
        head = newNode;
    }

    void addEnd(int data) {
        Node newNode = new Node(data);
        if (tail == null) {
            head = newNode;
        } else {
            newNode.prev = tail;
            tail.next = newNode;
        }
        tail = newNode;
    }

    void addAfter(Node prevNode, int data) {
        if (prevNode == null) return;
        Node newNode = new Node(data);
        newNode.next = prevNode.next;
        prevNode.next = newNode; // P -> N
        newNode.prev = prevNode; // N <- P
        if (newNode.next != null)
            newNode.next.prev = prevNode;
        else
            tail = newNode;
    }


    void traverseForward() {
        Node current = head;
        while (current != null) {
            System.out.println(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    void traverseBackward() {
        Node current = tail;
        while (current != null) {
            System.out.println(current.data + " ");
            current = current.prev;
        }
        System.out.println();
    }

    void removeFront() {
        if (head == null) return;
        head = head.next;
        if (head != null)
            head.prev = null;
        else
            tail = null;
    }

    void removeBack() {
        if (tail == null) return;
        tail = tail.prev;
        if (tail != null)
            tail.next = null;
        else
            head = null;
    }

    void removeEnd() {
        if (tail == null) return;
        tail = tail.prev;
        if (tail != null)
            tail.next = null;
        else
            head = null;
    }

    void removeMiddle(Node node) {
        if (node == null) return;
        if (node == head) {
            removeFront();
            return;
        }
        if (node == tail) {
            removeEnd();
            return;
        }
        //Update the previous node's next pointer
        node.prev.next = node.next;
        //update the next node's previous pointer
        node.next.prev = node.prev;
    }
}


