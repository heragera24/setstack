import java.util.*;

public class Task18 {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        System.out.println(deque.size());
        System.out.println(deque.isEmpty());

        deque.add(10);
        System.out.println(deque.size());
        System.out.println(deque.isEmpty());

        deque.remove();
        System.out.println(deque.size());
        System.out.println(deque.isEmpty());
    }
}