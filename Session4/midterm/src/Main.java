import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // I certify that the following is all my own work. Hunter Frisk - friskh@csp.edu
        Scanner scanner = new Scanner(System.in);
        scanner.useDelimiter("\n");
        HashSet<String> strings = new HashSet<String>();
        boolean running = true;
        do {
            String input = scanner.next();
            running = !input.equals("End");
            if (running) {
                strings.add(input);
            }
        } while (running);
        strings.forEach(System.out::println);
    }
}