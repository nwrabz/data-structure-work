public class LinkedListStack {
    private Node top;

    private class Node {
        int data;
        Node next;
    }

    public LinkedListStack() {
        this.top = null;
    }

    public void push(int value) {
        Node newNode = new Node();
        newNode.data = value;
        newNode.next = top;
        top = newNode;
        System.out.println(value + " added to the LinkedListStack. ");
    }

    public int pop() {
        if (top == null) {
            System.out.println("Stack is empty! Can't pop.");
            return -1;
        } else {
            int poppedValue = top.data; //Store the top element's data
            top = top.next; //Move top to the next node
            System.out.println("Popped element: " + poppedValue);
            return poppedValue;
        }
    }

    public int peek() {
        if (top == null) {
            System.out.println("Stack is empty! No elements to peek.");
            return -1; //Stack underflow
        } else {
            System.out.println("Top element: " + top.data);
            return top.data;
        }
    }

    public boolean isEmpty() {
        return top == null;
    }

}
