# Hash Table – Contact Directory

A Java implementation of a hash table that loads contact records from a CSV file and stores them using a custom hash table built from scratch. Demonstrates core data structure concepts including hashing, collision handling, and file I/O.

## How It Works

The program reads a CSV file containing first name, last name, and email for each contact, hashes each entry, and stores it in a custom hash table. The contents of the table are then printed to the console.

## Project Structure
├── Person.java            # Represents a contact (first name, last name, email)
├── PersonInfo.java        # Handles person data parsing
├── SimpleEntry.java       # Represents a single entry in the hash table
├── SimpleHashTable.java   # Custom hash table implementation
└── Project1App.java       # Entry point, loads CSV and runs the program

## How to Run

1. Clone the repository
2. Open the project in **Eclipse**
3. Add your CSV file with columns: `firstName, lastName, email`
4. Run `Project1App.java`

## Concepts Demonstrated

- Custom hash table implementation from scratch
- CSV file parsing and file I/O
- Object-oriented design with separate data and structure classes
- Hashing and collision handling
