package src.contactManager;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContactManager cm = new ContactManager();

        while(true){
            System.out.println("--- Contact Manager ---");
            System.out.println("1. Add Contact\n2. View Contacts\n3. Update Contact\n4. Delete Contact\n5. Exit");
            System.out.print("Enter your choice : ");
            int ch;
            try {
                ch = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid Choice! Try Again...");
                continue;
            }

            switch(ch){
                case 1 -> cm.addContact();
                case 2 -> cm.contactView();
                case 3 -> cm.updateContact();
                case 4 -> cm.deleteContact();
                case 5 -> {
                    System.out.println("Exiting...! Thank You.");
                    return;
                }
                default -> System.out.println("Invalid Choice! Try Again...");
            }
        }
    }
}
