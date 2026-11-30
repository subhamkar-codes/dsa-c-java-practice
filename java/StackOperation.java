public class StackOperation {
    private int size;
    private int top;
    private int[] arr;

    public StackOperation(int size) {
        this.size = size;
        this.top = -1;
        this.arr = new int[size];
        System.out.println("Stack has been created successfully\n");
    }

    public boolean isFull() {
        return top == size - 1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void push(int val) {
        if (isFull()) {
            System.out.println("Stack Overflow");
        } else {
            arr[++top] = val; // Shortcut: pre-increment and assign
        }
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        } else {
            return arr[top--]; // Shortcut: return value then decrement top
        }
    }

    // Additional Feature: Check current number of elements
    public int count() {
        return top + 1;
    }

    public static void main(String[] args) {
        StackOperation sp = new StackOperation(10);

        System.out.println("Before Pushing, Full:  " + sp.isFull());
        System.out.println("Before Pushing, Empty: " + sp.isEmpty());

        // Shortcut loop instead of writing 10 push() lines
        for (int i = 1; i <= 10; i++) {
            sp.push(i);
        }

        System.out.println("After pushing, Full: " + sp.isFull());
        System.out.println("After pushing, Empty: " + sp.isEmpty());
        System.out.println("Current elements in stack: " + sp.count());

        System.out.println("Popped " + sp.pop() + " from the Stack");
    }
}