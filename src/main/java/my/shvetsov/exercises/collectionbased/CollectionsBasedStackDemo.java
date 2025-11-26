package my.shvetsov.exercises.collectionbased;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Queue;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CollectionsBasedStackDemo {

  public static void main(String[] args) {
    Queue<Integer> stack = Collections.asLifoQueue(new ArrayDeque<>());
    stack.add(1);
    stack.add(5);
    stack.add(10);
    stack.add(7);
    log.info("Is the stack empty: {}", stack.isEmpty());
    log.info("Peeking the top element: {}", stack.peek());
    log.info("Popping the top element: {}", stack.poll());
    while (!stack.isEmpty()) {
      log.info("Getting the next element: {}", stack.poll());
    }
    log.info("Is the stack empty: {}", stack.isEmpty());
  }
}
