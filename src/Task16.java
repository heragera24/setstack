import java.util.*;

public class Task16 {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        deque.add(1);
        deque.add(2);
        deque.add(3);

        while (!deque.isEmpty()) {
            System.out.println(deque.poll());
        }
    }
}