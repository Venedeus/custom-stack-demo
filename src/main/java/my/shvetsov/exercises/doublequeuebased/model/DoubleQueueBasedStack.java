package my.shvetsov.exercises.doublequeuebased.model;

import java.util.ArrayDeque;
import java.util.Queue;
import my.shvetsov.exercises.CustomStack;

public class DoubleQueueBasedStack implements CustomStack {

  private Queue<Integer> current;
  private final Queue<Integer> temp;

  public DoubleQueueBasedStack() {
    current = new ArrayDeque<>();
    temp = new ArrayDeque<>();
  }

  @Override
  public void push(int x) {
    current.add(x);
  }

  @Override
  public int pop() {
    if (current.isEmpty()) {
      return -1;
    }
    int size = current.size();
    for (int i = 0; i < size - 1; i++) {
      temp.add(current.poll());
    }
    int value = current.poll();
    current = temp;
    return value;
  }

  @Override
  public int top() {
    if (current.isEmpty()) {
      return -1;
    }
    int size = current.size();
    for (int i = 0; i < size - 1; i++) {
      temp.add(current.poll());
    }
    int value = current.peek();
    temp.add(current.poll());
    current = temp;
    return value;
  }

  @Override
  public boolean isEmpty() {
    return current.isEmpty();
  }
}
