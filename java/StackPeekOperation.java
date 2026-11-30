import java.util.Arrays;

public class StackPeekOperation {
    private int size;
    private int top;
    private int[] arr;

    public StackPeekOperation(int size) {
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
            arr[++top] = val;
        }
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return arr[top--];
    }

    // Improved peek: also guards against i <= 0
    public int peek(int i) {
        int arrayInd = top - i + 1;
        if (i <= 0 || arrayInd < 0) {
            System.out.println("Invalid index");
            return -1;
        }
        return arr[arrayInd];
    }

    // Additional Feature: Search for a value and return its 1-based position from top
    public int search(int val) {
        for (int i = top; i >= 0; i--) {
            if (arr[i] == val) {
                return top - i + 1;
            }
        }
        return -1;
    }

    // Additional Feature: Print entire stack in one line using Arrays.copyOf
    public void display() {
        System.out.println("Stack (Bottom to Top): " + Arrays.toString(Arrays.copyOf(arr, top + 1)));
    }

    public static void main(String[] args) {
        StackPeekOperation sp = new StackPeekOperation(10);

        System.out.println("Before Pushing, Full:  " + sp.isFull());
        System.out.println("Before Pushing, Empty: " + sp.isEmpty());

        for (int i = 1; i <= 10; i++) {
            sp.push(i);
        }
        // sp.push(11);

        System.out.println("\n");

        for (int j = 1; j <= sp.top + 1; j++) {
            System.out.println("The value at position " + j + " is " + sp.peek(j));
        }

        // Using additional features
        System.out.println("\nPosition of 6 from top: " + sp.search(6));
        sp.display();
    }
}