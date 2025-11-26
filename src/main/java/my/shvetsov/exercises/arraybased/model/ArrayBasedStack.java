package my.shvetsov.exercises.arraybased.model;

import my.shvetsov.exercises.CustomStack;

public class ArrayBasedStack implements CustomStack {

  private Integer[] array;
  private int top;

  public ArrayBasedStack(int capacity) {
    array = new Integer[capacity];
    top = -1;
  }

  @Override
  public void push(int x) {
    if (top == array.length - 1) {
      throw new IllegalStateException("Stack overflow");
    }
    array[++top] = x;
  }

  @Override
  public int pop() {
    if (top == -1) {
      throw new IllegalStateException("Stack underflow");
    }
    return array[top--];
  }

  @Override
  public int top() {
    return array[top];
  }

  @Override
  public boolean isEmpty() {
    return top == -1;
  }
}
