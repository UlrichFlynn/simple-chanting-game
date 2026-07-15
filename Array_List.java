import java.util.Arrays;

/**
 * The following set of steps and code are adapted, modified
 * and improved version from:
 * Carrano, F. M., & Henry, T. M. (2019). Data Structures and Abstractions with Java. * (5th ed.). Pearson.
 */
public class Array_List<T> implements ListInterface<T> {

    private T[] list; // Array of list entries; ignore list[0]
    private int numberOfEntries;
    private static final int DEFAULT_CAPACITY = 25;
    private static final int MAX_CAPACITY = 10000;

    // Default constructor
    public Array_List() {
        this(DEFAULT_CAPACITY);
    }

    // Constructor with initial capacity
    public Array_List(int initialCapacity) {
        if (initialCapacity < DEFAULT_CAPACITY) {
            initialCapacity = DEFAULT_CAPACITY;
        } else if (initialCapacity > MAX_CAPACITY) {
            throw new IllegalArgumentException("Initial capacity exceeds the maximum allowed capacity.");
        }

        list = (T[]) new Object[initialCapacity + 1];
        numberOfEntries = 0;
    }

    /**
     * Add a new entry to the end of the list after verifying
     * the capacity using the ensureCapacity() method.
     */
    public void add(T newEntry) {
        ensureCapacity();
        list[numberOfEntries + 1] = newEntry;
        numberOfEntries++;
    }

    /**
     * Add a new entry at a specific position in the list.
     */
    public void add(int givenPosition, T newEntry) {
        if (givenPosition < 1 || givenPosition > numberOfEntries + 1) {
            throw new IndexOutOfBoundsException("Invalid position for add.");
        }

        ensureCapacity();
        makeRoom(givenPosition);
        list[givenPosition] = newEntry;
        numberOfEntries++;
    }

    /**
     * Remove an entry at a specific position.
     */
    public T remove(int givenPosition) {
        if (givenPosition < 1 || givenPosition > numberOfEntries) {
            throw new IndexOutOfBoundsException("Invalid position for remove.");
        }

        T removedEntry = list[givenPosition];
        removeGap(givenPosition);
        list[numberOfEntries] = null;
        numberOfEntries--;
        return removedEntry;
    }

    /**
     * Clears the list entirely.
     */
    public void clear() {
        for (int index = 1; index <= numberOfEntries; index++) {
            list[index] = null;
        }
        numberOfEntries = 0;
    }

    /**
     * Retrieve an entry at a specific position in the list.
     */
    public T getEntry(int givenPosition) {
        if (givenPosition < 1 || givenPosition > numberOfEntries) {
            throw new IndexOutOfBoundsException("Invalid position for getEntry.");
        }

        return list[givenPosition];
    }

    /**
     * Return the number of entries in the list.
     */
    public int getLength() {
        return numberOfEntries;
    }

    /**
     * Check if the list is empty.
     */
    public boolean isEmpty() {
        return numberOfEntries == 0;
    }

    // Double the size of the array list if it is full
    private void ensureCapacity() {
        int capacity = list.length - 1;
        if (numberOfEntries >= capacity) {
            int newCapacity = 2 * capacity;
            if (newCapacity > MAX_CAPACITY) {
                throw new IllegalStateException("Attempt to create an array list whose capacity exceeds the allowed maximum.");
            }
            list = Arrays.copyOf(list, newCapacity + 1);
        }
    }

    // Make room for a new entry at a specific position
    private void makeRoom(int givenPosition) {
        for (int index = numberOfEntries; index >= givenPosition; index--) {
            list[index + 1] = list[index];
        }
    }

    // Shift entries that are beyond the entry to be removed to the next lower position
    private void removeGap(int givenPosition) {
        for (int index = givenPosition; index < numberOfEntries; index++) {
            list[index] = list[index + 1];
        }
    }

    /**
     * Generate a string representation of the list.
     */
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }

        StringBuilder result = new StringBuilder("[");
        for (int index = 1; index <= numberOfEntries; index++) {
            result.append("<").append(list[index]).append(">");
            if (index < numberOfEntries) {
                result.append(", ");
            }
        }
        result.append("]");
        return result.toString();
    }
}
