import java.util.*;

public class Task2 {
    static Set<String> allowedUsers = new HashSet<>(Arrays.asList(
            "Ali", "Timur", "Aida"
    ));

    public static boolean isAllowed(String name) {
        return allowedUsers.contains(name);
    }

    public static void main(String[] args) {
        System.out.println(isAllowed("Ali"));   // true
        System.out.println(isAllowed("John"));  // false
    }
}