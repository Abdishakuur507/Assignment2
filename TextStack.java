import java.util.Arrays;
import java.util.EmptyStackException;

public class TextStack<T> {
    private static final int DEFAULT = 3;
    private int top;
    private T[] stack;

    public TextStack() {
        this(DEFAULT);
    }

    public TextStack(int initialCapacity) {
        top = 0;
        stack = (T[]) (new Object[initialCapacity]);
    }

    public void push(T element) {
        if (size() == stack.length) {
            expand();
        }
        stack[top] = element;
        top++;
    }

    private void expand() {
        stack = Arrays.copyOf(stack, stack.length * 2);
    }

    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        top--;
        T removed = stack[top];
        stack[top] = null;
        return removed;
    }

    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return stack[top - 1];
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Text Stack Elements:");
        for (int i = 0; i < top; i++) {
            System.out.println(stack[i]);
        }
        System.out.println();
    }

    public boolean isEmpty() {
        return top == 0;
    }

    public int size() {
        return top;
    }


    public static void main(String[] args) {
        TextStack<String> wordStack = new TextStack<>(2);
        wordStack.push("Hello");
        wordStack.push("World");
        wordStack.push("Java");
        wordStack.push("Programming");

        wordStack.display();

      
        String removed = wordStack.pop();
        System.out.println("Removed Element: " + removed);
        System.out.println("Top Element Now: " + wordStack.peek());
        System.out.println("Current Size: " + wordStack.size());
        System.out.println("Is Stack Empty: " + wordStack.isEmpty());
    }
}
