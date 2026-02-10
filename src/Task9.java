import java.util.*;

public class Task9 {
    public static void main(String[] args) {
        String sentence = "java is fun and java is powerful";

        String[] words = sentence.split(" ");
        Set<String> uniqueWords = new HashSet<>(Arrays.asList(words));

        System.out.println(uniqueWords);
    }
}