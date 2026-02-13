import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collections;

public class Main {

    public static int getKeyAt(String str, int at) {
        try {
            char ch = str.toLowerCase().charAt(at);
            int key = ch - 'a' + 1; //convert character to an integer value
            if (key > 26 || key < 0) {
                return 0; //non-alphabetical character
            }
            return key;
        } catch (IndexOutOfBoundsException e) {
            //no character
            return 0;
        }
    }

    /*
    In-place radix sort extended to sort a list of strings.
     */
    public static List<String> radixSortString(List<String> list, int len) {
        //I would normally prefer to use another list/array instead of sorting in-place,
        //but the price of RAM has more than doubled over the past year,
        //so it's probably best to minimize the memory footprint...
        if (list.size() <= 1) {
            return list; //inherently sorted
        }
        /*
            What type of collection should we use for our buckets?
            For our case, we are sorting a list of strings using a Radix sort.
            What we need for a bucket:
                * Fast append
                * Fast pop
            What we don't need for a bucket:
                * Random access
                * Fast iteration
            In theory, the best choice seems to be a LinkedList, but searching online leads
            me to believe that a LinkedList would be worse in practice.
            https://stackoverflow.com/questions/79595148/java-arraylist-and-linkedlist-performance

            CPUs work best on sequential data, and arrays are sequential.
            So in our case, an ArrayList is probably a better choice - even with the need to dynamically re-allocate
            arrays.
         */
        ArrayList<ArrayList<String>> buckets = new ArrayList<ArrayList<String>>(27);
        for (int i = 0; i < 27; i++) {
            buckets.add(new ArrayList<String>());
        }

        for (int charIndex = len - 1; charIndex >= 0; charIndex--) {
            System.out.println("Iterating on character index " + charIndex);
            for (String ele : list) {
                int key = getKeyAt(ele, charIndex); //convert character to key
                buckets.get(key).add(ele); //add to bucket for key
            }
            //return items to list
            int k = 0;
            for (ArrayList<String> bucket : buckets) {
                if (!bucket.isEmpty()) {
                    for (String s : bucket) {
                        System.out.println("\t" + s);
                        list.set(k++, s);
                    }
                    bucket.clear();
                }
            }
        }
        return list;
    }

    public static List<String> radixSortString(List<String> list) {
        int longest = 0;
        for (String s : list) {
            longest = Math.max(s.length(), longest);
        }
        return radixSortString(list, longest);
    }

    public static void main(String[] args) {
        System.out.println("Submitted by Hunter Frisk - friskh@csp.edu");
        System.out.println("I certify that this is my own work");

        ArrayList<String> list;
        try {
            List<String> words = Files.readAllLines(Paths.get("Words.txt"));
            list = new ArrayList<>(words);
        } catch (IOException e) {
            System.err.println("Error reading file Words.txt: " + e.getMessage());
            list = new ArrayList<>();
        }
        System.out.println("Initial: " + list);
        radixSortString(list);
    }
}