import java.util.*;

public class Task4 {
    public static void main(String[] args) {
        Set<String> names = new HashSet<>(Arrays.asList(
                "Ali", "Aida", "Timur", "John", "Sara"
        ));

        boolean removed = names.remove("John");

        System.out.println("Removed: " + removed);
        System.out.println("Set: " + names);
    }
}