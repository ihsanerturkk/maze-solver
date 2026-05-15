package com.mazesolver.datastructures;

@SuppressWarnings("unchecked")
public class Stack<T> {
    private Object[] data;
    private int top;
    private int capacity;

    public Stack(int initialCapacity) {
        this.capacity = initialCapacity;
        this.data = new Object[capacity];
        this.top = -1;
    }

    public void push(T item) {
        if (top >= capacity - 1) {
            capacity *= 2;
            Object[] newData = new Object[capacity];
            System.arraycopy(data, 0, newData, 0, top + 1);
            data = newData;
        }
        data[++top] = item;
    }

    public T pop() {
        if (isEmpty()) throw new RuntimeException("Stack underflow");
        T item = (T) data[top];
        data[top--] = null;
        return item;
    }

    public T peek() {
        if (isEmpty()) throw new RuntimeException("Stack is empty");
        return (T) data[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int size() {
        return top + 1;
    }
}
