package csc230Project1;

import java.util.NoSuchElementException;
import java.util.HashSet;
import java.util.LinkedList;

/**
 * Name: Jesse_Connell
 * N number: N00969959
 * @author Jesse_Connell
 * 
 * An implementation of a hash table using an array of SimpleEntry<K, V> linked lists.
 * This hash table uses a simple hashing mechanism where the hash code of a key
 * is compressed using modulo division to determine the storage index.
 * Collisions are  handled in this implementation, meaning that inserting
 * a new entry with an existing key will not overwrite the previous entry, but add to the linked list..
 *
 * @param <K> The type of the keys in this hash table.
 * @param <V> The type of the values stored in this hash table.
 */
public class SimpleHashTable<K, V> 
{

	/**
	 * The internal storage array for key-value pairs.
	 */
	private LinkedList<SimpleEntry<K,V>>[] hashtable;
	private int size;
	private int itemCount;
	private double loadFactor;
	private int threshold;
	private int collisionCount;
	private HashSet<K> keySet;

	/**
	 * Constructs a new SimpleHashTable with the given initial size and load factor.
	 * Initializes the hash table with empty linked lists and calculates the threshold
	 * for resizing based on the load factor.
	 */
	public SimpleHashTable() 
	{
		this.size = 5;
		this.loadFactor = 0.75;
		this.threshold = (int) (size * loadFactor);
		this.hashtable = (LinkedList<SimpleEntry<K,V>>[]) new LinkedList[size];
		this.itemCount = 0;
		this.collisionCount = 0;
		this.keySet = new HashSet<>();
		initializeTable();
	}

	/**
	 * Initializes the hash table by creating empty linked lists for each table entry.
	 * This method is called during construction to prepare the hash table for use.
	 */
	private void initializeTable() 
	{
		for (int i = 0; i < size; i++) 
		{
			hashtable[i] = new LinkedList<>();
		}
	}
	/**
	 * Inserts or updates a key-value pair in the hash table.
	 * This method calculates the hash index of the given key using
	 * hashCode() and compresses it with modulo division.
	 * If a key already exists in the computed index, the previous value is overwritten.
	 *
	 * @param key The key to insert.
	 * @param value The value associated with the key.
	 */
	public void put(K key, V value) 
	{
		int index = Math.abs(key.hashCode()) % size;
		LinkedList<SimpleEntry<K, V>> bucket = hashtable[index];
		
		 // If the bucket is not empty, a collision is happening
	    if (!bucket.isEmpty()) {
	        collisionCount++;  // <-- increment collision count here
	    }

		for (SimpleEntry<K, V> entry : hashtable[index]) 
		{
			if (entry.getKey().equals(key)) 
			{
				// Update existing entry
				entry.setValue(value);
				return;
			}
		}
		// If key doesn't exist, add a new entry
		hashtable[index].add(new SimpleEntry<>(key, value));
		itemCount++;
		
		// Add key to the key set
        keySet.add(key);

		// If the load factor is exceeded, resize the table
		if (itemCount > threshold) 
		{
			resize();
		}
	}

	/**
	 * Resizes the hash table to double its current size when the number of items
	 * exceeds the threshold determined by the load factor. The existing entries
	 * are rehashed and reinserted into the new table.
	 */
	private void resize() 
	{
		size *= 2;
		size++;
		threshold = (int) (size * loadFactor);
		LinkedList<SimpleEntry<K, V>>[] newTable = (LinkedList<SimpleEntry<K,V>>[]) new LinkedList[size];
		
		for (int i = 0; i < size; i++) 
		{
			newTable[i] = new LinkedList<>();
		}
		
		for (LinkedList<SimpleEntry<K, V>> list : hashtable) 
		{
			for (SimpleEntry<K, V> entry : list) 
			{
				int newIndex = Math.abs(entry.getKey().hashCode()) % size;
				newTable[newIndex].add(entry);
			}
		}
		
		hashtable = newTable;
		//System.out.println("Table resized to: " + size); testing the resizing
		collisionCount = 0; // Reset collision count after resizing
	}

	/**
	 * Retrieves the current number of collisions that have occurred during insertions.
	 *
	 * @return The number of collisions that have occurred.
	 */
	public int getCollisionCount() 
	{
		return collisionCount;
	}


	/**
	 * Retrieves the value associated with the given key.
	 * If the key does not exist, a NoSuchElementException is thrown.
	 *
	 * @param key The key whose associated value is to be retrieved.
	 * @return The value mapped to the specified key.
	 * @throws NoSuchElementException if the key is not found in the hash table.
	 */
	public V get(K key) 
	{
		int index = Math.abs(key.hashCode()) % size;

		for (SimpleEntry<K, V> entry : hashtable[index]) 
		{
			if (entry.getKey().equals(key)) 
			{
				return entry.getValue();
			}
		}

		throw new NoSuchElementException("Key not found: " + key);
	}

	/**
	 * Method used for testing. Prints all key-value pairs stored in the hash table.
	 * This method iterates through the internal storage array and prints each entry
	 * that is not null.
	 */
	public void printAll() 
	{
	    System.out.println("Printing all entries in the hash table:\n");
	    
	    // Iterate through each index of the hash table
	    for (int i = 0; i < hashtable.length; i++) 
	    {
	        // Check if there are entries at this index (bucket)
	        if (hashtable[i] != null) 
	        {
	            // Track the number of entries in the current bucket
	            int size = hashtable[i].size();
	            
	            // If there are multiple entries in this bucket, it indicates a collision
	            if (size > 1) {
	                System.out.println("\nIndex " + i + " has a collision: ");
	            }
	            
	            // Print all entries in the current bucket (including collisions)
	            for (SimpleEntry<K, V> entry : hashtable[i]) 
	            {
	                System.out.println(String.format("Index %d -> Key: %s, Value: %s", 
	                                                 i, entry.getKey(), entry.getValue()) + "\n");
	            }
	        }
	    }
	    System.out.println("\nEnd of hash table entries.\n");
	}
}
