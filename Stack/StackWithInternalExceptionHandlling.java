import java.util.EmptyStackException;
public class StackWithInternalExceptionHandlling {
    private int maxSize = 0;
    private int top = -1;
    private final int[] stackArray;

    public StackWithInternalExceptionHandlling(int size) {
        maxSize = size;
        stackArray = new int[maxSize];
    }

    public void push(int data) {
        try {
            if (isFull()) {
                throw new FullStackException("Stack is full! can't push " + data);
            }
            stackArray[++top] = data;
        } catch (FullStackException e) {
            System.out.println(e.getMessage());
        }
    }

    public void pop() {
        try {
            if (isEmpty()) {
                throw new EmptyStackException();
            }
            System.out.println("Popped: " + stackArray[top--]);
        } catch (EmptyStackException e) {
            System.out.println("Stack is empty! Cannot pop.");
        }
    }

    public void peek() {
        try {
            if (isEmpty()) {
                throw new EmptyStackException();
            }
            System.out.println("Top: " + stackArray[top]);
        } catch (EmptyStackException e) {
            System.out.println("Stack is empty! No top element.");
        }
    }

    public void printStack() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return;
        }
        System.out.print("Stack: ");
        for (int i = top; i >= 0; i--) {
            System.out.print(stackArray[i] + " ");
        }
        System.out.println();
    }

    public int size() {
        return (top + 1);
    }

    public boolean isEmpty() {
        return (top == -1);
    }

    public boolean isFull() {
        return (top == (maxSize - 1));
    }
}

