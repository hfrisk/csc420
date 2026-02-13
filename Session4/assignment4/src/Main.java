import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        scanner.nextLine(); //await next input
        System.out.println("\nNew RandomList with strings");
        RandomList<String> stringList = new RandomList<String>();
        String[] numbers = {"One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten"};
        for (int i = 0; i < 10; i++) {
            stringList.randomAdd(numbers[i]);
        }
        stringList.printList();
        scanner.nextLine(); //await next input
        stringList.printReverseList();
        scanner.nextLine(); //await next input
        String removedString = stringList.randomRemove();
        System.out.println("Removed Element: " + removedString);
        stringList.printList();
        stringList.randomAdd("Eleven");
        stringList.printList();
        String randomString = stringList.randomGet();
        System.out.println("Random Element: " + randomString);

        for (int i = 0; i < 5; i++) {
            try {
                String ele = stringList.get(i);
                System.out.println("Specific Element: " + stringList.get(i));
            } catch (IndexOutOfBoundsException err) {
                System.out.println("Specific Element: " + null);
            }
        }

        scanner.nextLine(); //await next input
        System.out.println("\nNew RandomList with integers");
        RandomList<Integer> list = new RandomList<Integer>();
        for (int i = 0; i < 10; i++) {
            list.randomAdd(i);
        }
        list.printList();
        scanner.nextLine(); //await next input


        for (int i = 0; i < 2; i++) {
            int removed = list.randomRemove();
            System.out.println("Removed Element: " + removed);
        }
        System.out.println("List after removals");
        list.printList();

        int get = list.randomGet();
        System.out.println("Random Item is: " + get);
    }
}