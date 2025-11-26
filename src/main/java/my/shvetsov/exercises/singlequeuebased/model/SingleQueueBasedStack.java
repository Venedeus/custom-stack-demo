package my.shvetsov.exercises.singlequeuebased.model;

import java.util.ArrayDeque;
import java.util.Queue;
import my.shvetsov.exercises.CustomStack;

public class SingleQueueBasedStack implements CustomStack {

  private final Queue<Integer> current;

  public SingleQueueBasedStack() {
    current = new ArrayDeque<>();
  }

  @Override
  public void push(int x) {
    current.add(x);
    int size = current.size();

    for (int i = 0; i < size - 1; i++) {
      current.add(current.poll());
    }
  }

  @Override
  public int pop() {
    return current.poll();
  }

  @Override
  public int top() {
    return current.peek();
  }

  @Override
  public boolean isEmpty() {
    return current.isEmpty();
  }
}
