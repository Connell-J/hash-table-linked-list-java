package csc230Project1;

import java.io.*;
import java.util.Scanner;

/**
 * Name: Jesse_Connell
 * N number: N00969959
 * @author Jesse_Connell
 * 
 * The application class serves as the entry point for the hash table application.
 * It loads data from a CSV file into a hash table and prints its contents.
 * This class demonstrates how to:
   Read data from a file using a BufferedReader
   Parse CSV data into objects, store objects in a hash table using a custom key and print all elements in the hash table
   But this hash table handles collisions with chaining
   
   I did use chatGPT to change the outputs for the toStrings and printALL methods, it looks way neater this way, and is easier to read.

 */
public class Project1App 
{
	/**
	 * The main method initializes the hash table, loads data from a CSV file, 
	 * and prints the stored records.
	 */
	public static void main(String[] args) 
	{
		// Create a hash table with LastName as the key and Person as the value
		SimpleHashTable<PersonInfo, Person> hashTable = new SimpleHashTable<>();
		
		/**
		//to test a collision
		// These are designed to collide by having similar hash codes
        PersonInfo p1 = new PersonInfo("AA", "1"); // hash("AA1")
        PersonInfo p2 = new PersonInfo("AB", "1"); // hash("AB1") – may land on same bucket as AA1
        PersonInfo p3 = new PersonInfo("AC", "1"); // hash("AC1") – try more to increase collision chance

        // Put all three
        hashTable.put(p1, new Person(p1, "Alice", "alice@example.com"));
        hashTable.put(p2, new Person(p2, "Bob", "bob@example.com"));
        hashTable.put(p3, new Person(p3, "Charlie", "charlie@example.com"));

        // Retrieve them
        System.out.println("Retrieved:");
        System.out.println(hashTable.get(p1));
        System.out.println(hashTable.get(p2));
        System.out.println(hashTable.get(p3));
	    */
		
		// Load data from CSV into the hash table
		loadCSV("MOCK_DATA.csv", hashTable);

		// Print all stored records
		hashTable.printAll();

		System.out.println("\nTotal collisions: " + hashTable.getCollisionCount());
	}

	/**
	 * Reads data from a CSV file and inserts each record into the provided hash table.
	 * Skips the header line, then parses each remaining line into a Person object.
	 * The key is a PersonInfo object built from last name and generated ID.
	 * 
	 * @param filename  The name of the CSV file to read (e.g., "MOCK_DATA.csv")
	 * @param hashTable The hash table where parsed Person objects will be stored
	 */
	public static void loadCSV(String filename, SimpleHashTable<PersonInfo, Person> hashTable) 
	{
		// Starting ID for each person (increments by 10 for uniqueness)
		int id = 100;
		try (Scanner scanner = new Scanner(new File(filename)))
		{
			scanner.nextLine(); // skip header

			while (scanner.hasNextLine()) 
			{
				String line = scanner.nextLine();
				Scanner lineScanner = new Scanner(line);
				lineScanner.useDelimiter(",");

				if (lineScanner.hasNext()) 
				{
					// Parse individual fields from the line
					String firstName = lineScanner.next();
					String lastName = lineScanner.next();
					String email = lineScanner.next();

					// Wrap it in Person and insert into hash table
					PersonInfo info = new PersonInfo(lastName, String.valueOf(id));
					Person person = new Person(info, firstName, email);
					// Insert the person into the hash table
					hashTable.put(info, person);

					id += 10;// Increment ID for the next person
				}

				lineScanner.close();
			}
		}

		catch (FileNotFoundException e) 
		{
			// Print an error message if file reading fails
			System.out.println("Error reading file: " + e.getMessage());
		}
	}
}