import java.util.EmptyStackException;
import java.util.Objects;

public class StackArray<T> implements Stack<T> {
    private int maxSize = 0;
    private int top = -1;
    private final Object[] stackArray;

    public StackArray(int size) {
        maxSize = size;
        stackArray = new Object[maxSize];
    }

    public void push(T data) {
        if (isFull()) {
            throw new FullStackException("Stack is full! Cannot push " + data);
        }
        stackArray[++top] = data;
    }

    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return (T) stackArray[top--];
    }

    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return (T) stackArray[top];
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
    @Override
    public int size() {
        return top + 1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == maxSize - 1;
    }
}

