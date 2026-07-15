
/**
 * This interface for the ADT list is a modified and improved version
 * from:  
 * Carrano, F. M., & Henry, T. M. (2019). Data Structures and Abstractions 
 * with Java. * (5th ed.). Pearson.
 *
 * Note entries in a list have positions that begin with 1.
 */
public interface ListInterface<T> {

    /**
     * Adds a new entry to the end of this list. Entries currently in 
	 * the list are unaffected. The list's size is increased by 1.
     *
     * @param newEntry The object to be added as a new entry.
     */
    public void add(T newEntry);
    
    /**
     * Adds a new entry at a specified position within this list. Entries
     * originally at and above the specified position are at the next higher
     * position within the list. The list's size is increased by 1.
     *
     * @param newPosition An integer that specifies the desired position 
	 * of the new entry (1-based index).
     * @param newEntry The object to be added as a new entry.
     * @throws IndexOutOfBoundsException if either newPosition is not in 
	 * the range [1, getLength() + 1].
     */
    public void add(int newPosition, T newEntry);
    
    /**
     * Removes the entry at a given position from this list. Entries originally
     * at positions higher than the given position are at the next lower
     * position within the list, and the list's size is decreased by 1.
     *
     * @param givenPosition An integer that indicates the position of the 
	 * entry to be removed (1-based index).
     * @return A reference to the removed entry, or null if the list is 
	 * empty or if givenPosition is out of bounds.
     * @throws IndexOutOfBoundsException if givenPosition is not in the 
	 * range [1, getLength()].
     */
    public T remove(int givenPosition);   

    /**
     * Retrieves the entry at a given position in this list.
     *
     * @param givenPosition An integer that indicates the position of the
     * desired entry (1-based index).
     * @return A reference to the indicated entry, or null if the list 
	 * is empty or if givenPosition is out of bounds.
     * @throws IndexOutOfBoundsException if givenPosition is not in the 
	 * range [1, getLength()].
     */
    public T getEntry(int givenPosition);
        
    /**
     * Gets the length of this list.
     *
     * @return The integer number of entries currently in the list.
     */
    public int getLength();

    
    /**
     * Checks whether this list is empty.
     *
     * @return True if the list is empty, or false if not.
     */
    public boolean isEmpty();
    
} // end ListInterface