# Simple Contact Management System

A simple console-based application written in Java for managing personal contacts. This project allows users to add, view, update, and delete contacts through a command-line interface.

## Features

- **Add Contact**: Add a new contact with name, contact number, and email.
- **View Contacts**: Display all saved contacts in a numbered list.
- **Update Contact**: Modify existing contact details (name, contact number, email).
- **Delete Contact**: Remove a contact from the list.

## Project Structure

- `src/contactManager/Contact.java`: Defines the Contact class with fields for name, contact number, and email.
- `src/contactManager/ContactManager.java`: Contains the ContactManager class that handles the list of contacts and operations like add, view, update, and delete.
- `src/contactManager/Main.java`: The main class with the menu-driven interface for user interaction.

## How to Run

1. Ensure you have Java installed on your system (JDK 8 or higher recommended).
2. Compile the Java files:
   ```
   javac src/contactManager/*.java
   ```
3. Run the application:
   ```
   java src.contactManager.Main
   ```
4. Follow the on-screen menu to manage your contacts.

## Usage

- Choose options from the menu by entering the corresponding number.
- For adding/updating contacts, enter the required information when prompted.
- Contact numbers are used as indices for viewing, updating, or deleting contacts.

## Requirements

- Java Development Kit (JDK) 8 or higher.

## Contributing

Feel free to fork this project and submit pull requests for improvements or additional features.

## License

This project is open-source and available under the MIT License.
