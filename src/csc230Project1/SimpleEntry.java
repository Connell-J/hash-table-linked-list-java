package csc230Project1;

import java.util.Map;

/**
 * Name: Jesse_Connell
 * N number: N00969959
 * @author Jesse_Connell
 * 
 * An implementation of the Map.Entry<K, V>} interface,
 * representing a key-value pair used in a hash table.
 * This class provides a basic structure for associating a key of type  K
 * with a value of type V. It is primarily used in SimpleHashTable
 * to store individual entries within the hash table.
 *
 * @param <K> The type of the key.
 * @param <V> The type of the value.
 */
public class SimpleEntry<K, V> implements Map.Entry<K, V> 
{

	/** The key associated with this entry. */
	private K key;

	/** The value associated with this entry. */
	private V value;

	/**
	 * Constructs a new SimpleEntry object with the given key and value.
	 *
	 * @param key The key to be stored in this entry.
	 * @param value The value associated with the key.
	 */
	public SimpleEntry(K key, V value) 
	{
		this.key = key;
		this.value = value;
	}

	/**
	 * Retrieves the key associated with this entry.
	 *
	 * @return The key of type code K.
	 */
	@Override
	public K getKey() 
	{
		return key;
	}

	/**
	 * Retrieves the value associated with this entry.
	 *
	 * @return The value of type V.
	 */
	@Override
	public V getValue()
	{
		return value;
	}

	/**
	 * Updates the value associated with this key.
	 * This method replaces the current value with a new one and returns
	 * the old value, allowing tracking of previous state changes.
	 *
	 * @param newValue The new value to be assigned to this entry.
	 * @return The old value that was previously stored.
	 */
	@Override
	public V setValue(V newValue) 
	{
		V oldValue = getValue(); // Store the current value before updating
		value = newValue;        // Assign the new value
		return oldValue;         // Return the previous value
	}
	
}


