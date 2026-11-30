public class StackTopBottom {
    private int size;
    private int top;
    private int[] arr;

    public StackTopBottom(int size) {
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

    public int peek(int i) {
        int arrayInd = top - i + 1;
        if (i <= 0 || arrayInd < 0) {
            System.out.println("Invalid index");
            return -1;
        }
        return arr[arrayInd];
    }

    // Safe check added so empty stack doesn't throw ArrayIndexOutOfBoundsException
    public int stackTop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return arr[top];
    }

    public int stackBottom() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return arr[0];
    }

    // Additional Feature: Quickly reset the stack
    public void clear() {
        top = -1;
        System.out.println("Stack cleared.");
    }

    public static void main(String[] args) {
        StackTopBottom sp = new StackTopBottom(10);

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

        System.out.println("The top of the Stack is " + sp.stackTop());
        System.out.println("The Bottom of the Stack is " + sp.stackBottom());

        // Additional feature demo
        sp.clear();
        System.out.println("After clear, Empty: " + sp.isEmpty());
    }
}