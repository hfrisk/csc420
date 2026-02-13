import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class Main {
    public static <E> void shuffle(ArrayList<E> list) {
        //fisher-yates shuffle
        Random rng = new Random();
        for (int i = list.size() - 1; i >= 0; i--) {
            int roll = rng.nextInt(0, i+1);
            E ele = list.get(roll);
            list.set(roll, list.get(i));
            list.set(i, ele);
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> numList = new ArrayList<Integer>(Arrays.asList(new Integer[]{1,2,3,4,5}));
        System.out.println("Unshuffled list: " + numList);
        shuffle(numList);
        System.out.println("Shuffled list: " + numList);
    }
}