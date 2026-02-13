import java.util.Random;


public class RandomList<E> {
    private final Random rng;
    private Node<E> first;
    private Node<E> last;
    private int length = 0;

    RandomList() {
        System.out.println("Hunter Frisk - friskh@csp.edu");
        System.out.println("I certify that this is my own work.");
        rng = new Random();
    }

    public E randomRemove() {
        if (length == 0) {
            throw new IndexOutOfBoundsException();
        }
        int roll = rng.nextInt(0, length);
        return remove(roll);
    }

    public void randomAdd(E ele) {
        if (length == 0) {
            add(0, ele);
            return;
        }
        int roll = rng.nextInt(0, length);
        add(roll, ele);
    }

    public E randomGet() {
        if (length == 0) {
            throw new IndexOutOfBoundsException();
        }
        int roll = rng.nextInt(0, length);
        return get(roll);
    }

    public void printList() {
        System.out.println("Displaying List using element's default toString() method");
        Node<E> n = first;
        int i = 1;
        while (n != null) {
            System.out.println("\t" + i++ + "> " + n.ele);
            n = n.next;
        }
    }

    public void printReverseList() {
        System.out.println("Displaying Reverse List using element's default toString() method");
        Node<E> n = last;
        int i = length;
        while (n != null) {
            System.out.println("\t" + i-- + "> " + n.ele);
            n = n.prev;
        }
    }

    private Node<E> seek(int index) {
        if (index >= length || index < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (index < length / 2) {
            Node<E> n = first;
            for (int i = 0; i < index; i++) {
                n = n.next;
            }
            return n;
        } else {
            Node<E> n = last;
            for (int i = length - 1; i > index; i--) {
                n = n.prev;
            }
            return n;
        }
    }

    public void add(E ele) {
        add(length, ele);
    }

    public void add(int index, E ele) throws IndexOutOfBoundsException {
        if (index > length || index < 0) {
            throw new IndexOutOfBoundsException();
        } else if (first == null && last == null) {
            first = new Node<E>(ele);
            last = first;
        } else if (index == 0) {
            Node<E> oldFirst = first;
            first = new Node<E>(ele);
            first.next = oldFirst;
            oldFirst.prev = first;
        } else if (index == length) {
            Node<E> oldLast = last;
            last = new Node<E>(ele);
            last.prev = oldLast;
            oldLast.next = last;
        } else {
            Node<E> n0 = seek(index);
            Node<E> n1 = n0.prev;
            Node<E> newNode = new Node<E>(ele);
            n1.next = newNode;
            newNode.prev = n1;
            newNode.next = n0;
            n0.prev = newNode;
        }
        length++;
    }

    public E get(int index) {
        return seek(index).ele;
    }

    public E remove(int index) {
        Node<E> removed = seek(index);
        Node<E> n0 = removed.prev;
        Node<E> n1 = removed.next;
        if (removed == first) {
            first = n1;
        }
        if (removed == last) {
            last = n0;
        }
        if (n0 != null) {
            n0.next = n1;
        }
        if (n1 != null) {
            n1.prev = n0;
        }
        length--;
        return removed.ele;
    }

    static class Node<E> {
        Node<E> next;
        Node<E> prev;
        E ele;

        Node(E ele) {
            this.ele = ele;
        }
    }
}
