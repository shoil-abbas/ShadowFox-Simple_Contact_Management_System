package src.contactManager;
import java.util.ArrayList;
import java.util.Scanner;

public class ContactManager {
    private ArrayList<Contact> contacts = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Add Contact
    public void addContact(){
        System.out.print("Enter Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Contact Number : ");
        String contactNo = sc.nextLine();

        System.out.print("Enter Email Account : ");
        String email = sc.nextLine();

        contacts.add(new Contact(name, contactNo, email));
        System.out.println("Contact saved...");
    }

    // View Contact
    public void contactView(){
        if(contacts.isEmpty()){
            System.out.println("No Contacts Found...");
            return;
        }
        System.out.println("Your Contact List");
        int index = 1;
        for(Contact c : contacts){
            System.out.println(index + ". " + c.toString());
            index++;
        }
        System.out.println();
    }

    // Update Contact
    public void updateContact(){
        contactView();

        System.out.print("\nEnter Contact Number to update : ");
        int index = Integer.parseInt(sc.nextLine());

        if(index < 1 || index > contacts.size()){
            System.out.println("Invalid Contact Number.\n");
            return;
        }

        Contact contact = contacts.get(index - 1);

        System.out.print("Enter new name (leave blank to keep unchanged) :");
        String name = sc.nextLine();
        if(!name.isEmpty()) contact.setName(name);

        System.out.print("Enter new Contact number (leave blank to keep unchanged) : ");
        String contactNo = sc.nextLine();
        if(!contactNo.isEmpty()) contact.setContactNo(contactNo);

        System.out.print("Enter new Email Account (leave blank to keep unchanged) : ");
        String email = sc.nextLine();
        if(!email.isEmpty()) contact.setEmail(email);

        System.out.println("Contact updated successfully!\n");
    }

    // Delete Contact
    public void deleteContact(){
        contactView();

        System.out.print("\nEnter Contact Number to delete : ");
        int index = Integer.parseInt(sc.nextLine());

        if(index < 1 || index > contacts.size()){
            System.out.println("Invalid Contact Number.\n");
            return;
        }

        contacts.remove(index - 1);
        System.out.println("Contact deleted successfully!\n");
    }
}
