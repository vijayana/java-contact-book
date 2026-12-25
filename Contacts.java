import java.util.Scanner;
import java.util.HashMap;

public class Contacts {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Contact> contacts = new HashMap<>();

        while (true) {
            System.out.println("\n1. Add  2. Search  3. List  4. Delete  5. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Phone: ");
                String phone = sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                Contact old = contacts.put(name, new Contact(name, phone, email));
                System.out.println(old == null ? "Saved: " + name : "Updated: " + name);
            } else if (choice == 2) {
                System.out.print("Search name: ");
                String name = sc.nextLine();
                Contact c = contacts.get(name);
                System.out.println(c == null ? "Not found: " + name : c);
            } else if (choice == 3) {
                if (contacts.isEmpty()) System.out.println("No contacts");
                for (Contact c : contacts.values()) System.out.println(c);
            } else if (choice == 4) {
                System.out.print("Delete name: ");
                String name = sc.nextLine();
                System.out.println(contacts.remove(name) == null ? "Not found: " + name : "Deleted: " + name);
            } else if (choice == 5) {
                System.out.println("Bye");
                break;
            } else System.out.println("Invalid choice");
        }
        sc.close();
    }
}
