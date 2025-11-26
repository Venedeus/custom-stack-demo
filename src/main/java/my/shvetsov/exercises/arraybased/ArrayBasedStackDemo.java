package my.shvetsov.exercises.arraybased;

import java.util.ArrayDeque;
import java.util.Collections;
import lombok.extern.slf4j.Slf4j;
import my.shvetsov.exercises.arraybased.model.ArrayBasedStack;

@Slf4j
public class ArrayBasedStackDemo {

  public static void main(String[] args) {
    Collections.asLifoQueue(new ArrayDeque<>());
    ArrayBasedStack stack = new ArrayBasedStack(5);
    stack.push(1);
    stack.push(5);
    stack.push(10);
    stack.push(7);
    log.info("Is the stack empty: {}", stack.isEmpty());
    log.info("Peeking the top element: {}", stack.top());
    log.info("Popping the top element: {}", stack.pop());
    while (!stack.isEmpty()) {
      log.info("Getting the next element: {}", stack.pop());
    }
    log.info("Is the stack empty: {}", stack.isEmpty());
  }
}
