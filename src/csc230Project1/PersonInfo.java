package csc230Project1;
/**
 * Name: Jesse_Connell
 * N number: N00969959
 * @author Jesse_Connell
 * 
 * The PersonInfo class represents a person's last name and id and provides two custom hash functions.
 * This class is designed to be used as a key in a hash table, 
 * meaning it overrides the hashCode() method to use the hashing provided.
 * It also includes getter and setter methods for flexibility.
 * 
 * Hashing provided by chatGPT
 */

public class PersonInfo 
{
	 /** The last name as a string. */
	private String lastName;
	 /** The ID as a string. */
    private String id;

    /**
     * Constructs a PersonInfo object with the given name and id.
     *
     * @param lastName The last name to be stored.
     * @param id the id to be stored
     */
    public PersonInfo(String lastName, String id) 
    {
        this.lastName = lastName;
        this.id = id;
    }

    /**
     * Retrieves the last name.
     *
     * @return The stored last name.
     */
    public String getName() 
    {
        return lastName;
    }

    /**
     * Sets a new last name.
     *
     * @param name The new last name.
     */
    public void setName(String lastName) 
    {
        this.lastName = lastName;
    }
    
    /**
     * Retrieves the ID.
     *
     * @return The stored ID.
     */
    public String getId() 
    {
        return id;
    }

    /**
     * Sets a new ID.
     *
     * @param id The new ID.
     */
    public void setId(String id) 
    {
        this.id = id;
    }

    /**
     * Returns a string representation of the last name and id.
     *
     * @return The last name and id as a string.
     */
    @Override
    public String toString() 
    {
        return String.format("Last Name: %s, ID: %s", lastName, id);
    }
    
    /**
     * Checks if this PersonInfo is equal to another object.
     * Two PersonInfo objects are considered equal if they have the same
     * last name and the same ID.
     *
     * @param o the object to compare with
     * @return true if the objects are the same type and have matching last name and ID, false otherwise
     */
    @Override
    public boolean equals(Object thePersonInfo)
    {
        if (this == thePersonInfo) return true;   
        if (thePersonInfo == null || getClass() != thePersonInfo.getClass()) return false;
        
        PersonInfo otherPersonInfo = (PersonInfo) thePersonInfo;
        return lastName.equals(otherPersonInfo.lastName) && id.equals(otherPersonInfo.id);
    }

    /**
     * hashCode1 is a simple hashing algorithm that generates a hash code 
     * for a PersonInfo object by concatenating the `lastName` and `id` fields,
     * and then summing the ASCII values of each character in the resulting string.
     * This method produces a basic hash value based on the combined string of 
     * `lastName` and `id`, which helps in determining the hash bucket for storage 
     * in a hash table.
     *
     * This approach works well when the `id` values are sequential and have a 
     * relatively small range, but it is less collision-resistant than more 
     * sophisticated hashing methods.
     *
     * @return The computed hash code as an integer value.
     * @source Hash function concept provided by ChatGPT (OpenAI)
     */
    private int hashCode1() 
    {
        int hash = 0;  // Initialize the hash value to 0, which will be incremented.
        
        // Concatenate the lastName and id fields to create a single combined string
        String combined = lastName + id;

        // Loop through each character in the combined string to process it
        for (int i = 0; i < combined.length(); i++) 
        {
            // Add the ASCII value of each character to the hash value
            hash += combined.charAt(i);
        }

        // Return the final computed hash value
        return hash;
    }

    
    /**
     * hashCode2 is a more advanced hashing algorithm that generates a hash code 
     * for a PersonInfo object by concatenating the `lastName` and `id` fields, 
     * and then applying a prime multiplier (37) to each character’s value.
     * The algorithm starts with a non-zero initial value (17) to avoid collisions 
     * that may occur if the initial value is zero. It then iterates through each 
     * character in the concatenated string and combines them in a more complex 
     * way using multiplication and addition.
     *
     * This method is designed to distribute hash codes more evenly across the 
     * hash table, reducing the chances of collisions compared to simple algorithms.
     *
     * @return The computed hash code as an integer value.
     * @source Hash function concept provided by ChatGPT (OpenAI)
     */
    private int hashCode2() 
    {
        int hash = 17;  // Start with a non-zero constant (17) to prevent collisions.
        int prime = 37; // Use a prime multiplier (37) to improve distribution of hash codes.
        
        // Concatenate the lastName and id fields to create a single combined string
        String combined = lastName + id;

        // Loop through each character in the combined string to process it
        for (int i = 0; i < combined.length(); i++) 
        {
            // Multiply the current hash by the prime number (37) and add the character's ASCII value
            hash = hash * prime + combined.charAt(i);
        }

        // Return the final computed hash value
        return hash;
    }

    
    @Override
    //overrides java's hash code method, returns one of the hash codes to make it easier to test.
    public int hashCode() 
    {
    	return hashCode1(); // simpler hashing algorithm but has 3 less collisions than hash code2
      // return hashCode2(); tests the second hashing, has 18 collisions
       // return 42; used so all keys collide at the same bucket to test chaining 
    }

}
