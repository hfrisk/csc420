import java.util.Iterator;

public class FibonacciIterator implements Iterator<Integer> {
    int prev = 0;
    int cur = 1;
    int max;

    FibonacciIterator(int max) {
        this.max = max;
    }

    @Override
    public boolean hasNext() {
        return prev <= max;
    }

    @Override
    public Integer next() {
        int r = prev;
        int next = prev + cur;
        prev = cur;
        cur = next;
        return r;
    }
}
