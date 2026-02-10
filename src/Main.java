import java.util.*;
public class Main {
    public static void main(String[] args) {
                List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 4, 4, 4, 5);
                Set<Integer> unique = new HashSet<>(numbers);

                System.out.println(unique);
            }
        }