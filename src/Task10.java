import java.util.*;

public class Task10 {
    public static void main(String[] args) {
        String[] words = {"Apple", "apple", "APPLE", "Banana"};

        Set<String> unique = new HashSet<>();

        for (String word : words) {
            unique.add(word.toLowerCase());
        }

        System.out.println(unique);
    }
}