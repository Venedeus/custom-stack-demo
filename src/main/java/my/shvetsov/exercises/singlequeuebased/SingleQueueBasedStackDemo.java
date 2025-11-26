package my.shvetsov.exercises.singlequeuebased;

import lombok.extern.slf4j.Slf4j;
import my.shvetsov.exercises.singlequeuebased.model.SingleQueueBasedStack;

@Slf4j
public class SingleQueueBasedStackDemo {

  public static void main(String[] args) {
    SingleQueueBasedStack stack = new SingleQueueBasedStack();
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
