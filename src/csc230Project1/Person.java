package csc230Project1;
/**
 * Name: Jesse_Connell
 * N number: N00969959
 * @author Jesse_Connell
 * 
 * The Person class represents an individual with a first name, wrapped last name and id, and email.
 * This class is used as the value in a hash table where PersonInfo objects act as keys.
 * By encapsulating the last name and ID within the PersonInfo class, we ensure better hash-based
 * operations.
 */
public class Person 
{
	/** The last name of the person and id, represented as a {@code PersonInfo} object. Used as the key */
	private PersonInfo personInfo;
	/** The first name of the person. */
	private String firstName;
	/** The email address of the person. */
	private String email;

	/**
	 * Constructs a new Person object with the given person info, first name,, and email.
	 *
	 * @param personInfo, last name and id, wrapped in a personInfo object.
	 * @param first The first name of the person.
	 * @param email The email address of the person.
	 */
	public Person(PersonInfo personInfo, String firstName, String email) 
	{
		this.personInfo = personInfo;
		this.firstName = firstName;
		this.email = email;
	}

	/**
     * Retrieves the last name and ID of the person.
     * The last name and ID are originally stored as a PersonInfo object,
     * but this method returns its string representation.
     *
     * @return The last name and ID as a String.
     */
	public PersonInfo getPersonInfo() 
	{
		return personInfo;
	}

	/**
     * Retrieves the first name of the person.
     *
     * @return The first name
     */
    public String getFirst() 
    {
        return firstName;
    }

    /**
     * Retrieves the email of the person.
     *
     * @return The email as a String.
     */
    public String getEmail() 
    {
        return email;
    }
    
    /**
     * Updates the first name of the person.
     *
     * @param fName The new first name.
     */
    public void setFirst(String fName) 
    {
        this.firstName = fName;
    }

    /**
     * Updates the email of the person.
     *
     * @param email The new email address.
     */
    public void setEmail(String email) 
    {
        this.email = email;
    }

    /**
     * Returns a formatted string representation of the person.
     * @return A string containing the person's full name and email.
     */
    @Override
    public String toString() 
    {
        return String.format("Person Info: %s, First Name: %s,, Email: %s", 
                             personInfo, firstName, email);
    }
}
