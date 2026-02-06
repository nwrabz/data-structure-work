public class ArrayStack {
    private final int[] stack;
    private int top;

    public ArrayStack(int size) {
        stack = new int[size];
        top = -1;
    }

    public void push(int value) {
        if (top == stack.length - 1)
            System.out.println("Stack is full! Can't push.");
        else {
            stack[++top] = value;
            System.out.println(value + " added to the ArrayStack");
        }
    }

    public int pop() {
        if (top == -1) {
            System.out.println("Stack is empty! Can't pop.");
            return -1;
        } else {
            int poppedValue = stack[top--];
            System.out.println("Popped element: "+ poppedValue);
            return poppedValue;
        }
    }

    public int peek(){
        if (top == -1){
            System.out.println("Stack is empty! No elements to peek.");
            return -1; //Stack underflow
        }else {
            System.out.println("Top element: "+ stack[top]);
            return stack[top];
        }
    }

    public void display(){
        if (top == -1){
            System.out.println("Stack is empty.");
            return;
        }
        System.out.println("Actions in stack: ");
        for (int i = top; i > 0; i--)
            System.out.println(stack[i]);
        System.out.println();
    }

    public boolean isEmpty(){
        return top == -1;
    }


    public static void main(String[] args) {
        //LinkedListStack stack = new LinkedListStack();
        ArrayStack stack = new ArrayStack(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        System.out.println(stack.isEmpty());
        stack.display();
        stack.pop();
        stack.display();
    }
}
