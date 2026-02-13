package session2;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.*;

public class App {
    // Comparators for sorting and searching.
    static Comparator<Band> timeComparator = new Comparator<Band>() {
        @Override
        public int compare(Band o1, Band o2) {
            int t1 = Math.round(o1.time() * 100);
            int t2 = Math.round(o2.time() * 100);
            return t1 - t2;
        }
    };
    static Comparator<Band> nameComparator = new Comparator<Band>() {
        @Override
        public int compare(Band o1, Band o2) {
            return o1.name().compareToIgnoreCase(o2.name());
        }
    };

    /*
    Finds the needle in a given list and returns the index. If the needle could not be found,
    returns the index where it could be inserted while maintaining sort order
     */
    public static int myBinarySearch(List<Band> bandList, Band search, Comparator<Band> comparator, int min, int max) {
        if (min > max) {
            return min;
        }
        int midIndex = (max + min) / 2;
        Band b0 = bandList.get(midIndex);
        int c0 = comparator.compare(search, b0);

        if (c0 == 0) { //found
            return midIndex;
        } else if (c0 < 0) { //search is to the left
            Band b1 = bandList.get(min);
            int c1 = comparator.compare(search, b1);
            if (c1 <= 0) {
                return min;
            } else {
                return myBinarySearch(bandList, search, comparator, min + 1, midIndex - 1);
            }
        } else { //search is to the right
            Band b1 = bandList.get(max);
            int c1 = comparator.compare(search, b1);
            if (c1 == 0) {
                return max;
            } else if (c1 > 0) {
                return max + 1;
            } else {
                return myBinarySearch(bandList, search, comparator, midIndex + 1, max - 1);
            }
        }
    }

    public static int myBinarySearch(List<Band> bandList, Band search, Comparator<Band> comparator) {
        return myBinarySearch(bandList, search, comparator, 0, bandList.size()-1);
    }
    public static ArrayList<Band> sortBandInfo(List<Band> bandList, Comparator<Band> comparator) {
        //insertion sort implementation
        ArrayList<Band> sortedList = new ArrayList<>(bandList);
        if (bandList.size() <= 1) {
            // list is inherently sorted
            return sortedList;
        }

        for (int i = 1; i < sortedList.size(); i++) {
            Band b0 = sortedList.get(i);
            int j = i - 1;
            /*
            I wonder, since the elements to the left of the cursor are sorted,
            could we use a search algorithm to find out where this should be placed?
            I looked it up - it turns out there's an algorithm called
            binary insertion sort which does just that.
             */
            //walk back, shift elements right
            while (j >= 0 && comparator.compare(sortedList.get(j), b0) > 0) {
                sortedList.set(j + 1, sortedList.get(j));
                j = j - 1;
            }
            sortedList.set(j+1, b0);
        }
        return sortedList;
    }

    public static void sortIntegers(int[] arr) {
        if (arr.length <= 1) {
            return;
        }
        for (int i = 1; i < arr.length; i++) {
            int j = i - 1;
            int current = arr[i];
            //walk back until we've found the correct position
            while (j >= 0 && current < arr[j]) {
                arr[j+1] = arr[j]; //shift value right
                j--;
            }
            arr[j+1] = current;
        }
    }

    public static Optional<Band> searchName(List<Band> bandList, String bandName) {
        //I implemented this first, so it has more rambling and experimentation in it compared to searchTime - which uses a simple linear search.
        /*
        Out of curiosity, I wanted to see how different search implementations compared.
        1. Apply a non-linear search algorithm.
            1a. Java's built-in Collections.binarySearch() method for comparison's sake.
            1b. My own binary search algorithm, which checks to see if the needle
                is within the upper and lower bounds of the array.
            In either case, the data must be sorted.
        2. A linear search. Best case O(1), worst case O(n); works on unsorted data.
            Dead-simple to implement.
        3. Filtering a stream. Best and worse case are both O(n); works on unsorted data.
            All elements must be traversed.
            3a. Serial implementation.
                Undoubtedly slower than a linear search.
            3b. Parallel implementation.
                Java stream parallelism and filtering makes this easy.
                Comes with a significant amount of performance overhead.
        I've never tried parallelism in Java, so I figured now would be a fun time to experiment with all of these options,
        and see which ends up being the fastest for our use case.
         */
        // 1a. Search a sorted array, built-in binary search
        // SearchLib.searchBuiltInBinary(sortedBandList, bandName);
        // 1b. Search a sorted array, my binary search implementation
        Band search = new Band(bandName, 0.0F);
        int index = myBinarySearch(bandList, search, nameComparator);
        if (index < bandList.size() && nameComparator.compare(bandList.get(index), search) == 0) {
            return Optional.of(bandList.get(index));
        }
        /*
        // 2. Linear search via for loop
        SearchLib.searchLinear(bandList, band -> {
            return band.name().equalsIgnoreCase(bandName);
        });
        // 3a. Serial filtered search
        SearchLib.searchFilteredSerial(bandList, band -> {
            return band.name().equalsIgnoreCase(bandName);
        });
        // 3b. Parallel filtered search.
        SearchLib.searchFilteredParallel(bandList, band -> {
            return band.name().equalsIgnoreCase(bandName);
        });
         */
        /*

        Out of all the options, my binary search and Java's built-in
        binary search were tied when it came to finding data that existed in the list,
        but my algorithm performed better for data that wasn't on the list.

        My search usually performed slightly better when the needle we're
        looking for is NOT in the list,
        while being roughly on par with the built-in binary search.

        Curiously, serial stream filtering almost always
        outperformed a linear search.

        Parallel stream filtering made for the slowest search,
        as the performance overhead outweighed the potential benefits in our case.

        I suppose the takeaway here is that it's important to pick the right algorithm for the job,
        and that picking the right algorithm is often a matter of profiling...
         */
        return Optional.empty();
    }

    /*
    Accepts a list of bands, a set time, and returns an optional value containing the band with the closest set time.
     */
    public static Band searchTime(List<Band> bandList, Float time) {
        //find closest result
        Band closest = null;
        float d0 = Float.MAX_VALUE;
        for (Band band : bandList) {
            if (band.time().equals(time)) { // found a 1:1 match
                return band;
            }
            float d1 = Math.abs(band.time() - time);
            if (d1 < d0) {
                closest = band;
                d0 = d1;
            }
        }
        return closest;
    }

    public static ArrayList<Band> loadBandInfoFile() throws FileNotFoundException {
        BufferedReader reader = new BufferedReader(new FileReader("bandinfo.txt"));
        return new ArrayList<Band>(reader.lines().filter(line -> {
            return !line.isEmpty(); //ignore whitespace lines
        }).map(line -> {
            String[] deets = line.split("\\|");
            String name = deets[0];
            String timeStr = deets[1];
            Float time = Float.parseFloat(timeStr);
            return new Band(name, time);
        }).toList());
    }

    public static void main(String[] args) {
        System.out.println("Submitted by Hunter Frisk - friskh@csp.edu");
        System.out.println("I certify that this is my own work");

        // begin program by initializing bands table
        ArrayList<Band> bands;
        try {
            bands = loadBandInfoFile();
        } catch (FileNotFoundException e) {
            System.out.println("Failed to find bandinfo.txt");
            return;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        if (bands.isEmpty()) {
            System.out.println("bandinfo.txt was empty.");
            return;
        }
        //sort band list
        bands = sortBandInfo(bands, nameComparator);

        //user input
        Scanner inputScanner = new Scanner(System.in);
        inputScanner.useDelimiter("\n");
        while (true) {
            System.out.println("Search by Band Name (1) or Set Time (2):");
            String choice = inputScanner.next().trim();
            if (choice.equals("1")) {
                System.out.print("Enter band name: ");
                String bandName = inputScanner.next().trim();
                searchName(bands, bandName).ifPresentOrElse(band -> {
                    System.out.println("Band found is " + band);
                }, () -> {
                    System.out.println("Band [" + bandName + "] was not found.");
                });
            } else if (choice.equals("2")) {
                System.out.print("Enter the set time (HH.MM) you are looking for: ");
                String timeInput = inputScanner.next();
                float hhmm = Float.parseFloat(timeInput);
                Band closestBand = searchTime(bands, hhmm);
                System.out.println("Band with the closest set time is: " + closestBand);
            } else {
                System.out.println("Invalid input.");
            }
        }

    }
}
