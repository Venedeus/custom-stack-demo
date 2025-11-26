package my.shvetsov.exercises.arraylistbased.model;

import java.util.ArrayList;
import my.shvetsov.exercises.CustomStack;

public class ArrayListBasedStack extends ArrayList<Integer> implements CustomStack {

  @Override
  public void push(int x) {
    add(x);
  }

  @Override
  public int pop() {
    return remove(size() - 1);
  }

  @Override
  public int top() {
    return get(size() - 1);
  }
}
