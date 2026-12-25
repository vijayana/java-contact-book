import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class Contacts {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> contacts = new HashMap<>();

        while (true) {
            System.out.println("\n1. Add  2. Search  3. List  4. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Phone: ");
                String phone = sc.nextLine();
                contacts.put(name, phone);
                System.out.println("Saved: " + name);
            } else if (choice == 2) {
                System.out.print("Search name: ");
                String name = sc.nextLine();
                if (contacts.containsKey(name)) {
                    System.out.println(name + ": " + contacts.get(name));
                } else {
                    System.out.println("Not found: " + name);
                }
            } else if (choice == 3) {
                if (contacts.isEmpty()) System.out.println("No contacts");
                for (Map.Entry<String, String> e : contacts.entrySet()) {
                    System.out.println(e.getKey() + ": " + e.getValue());
                }
            } else if (choice == 4) {
                System.out.println("Bye");
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
        sc.close();
    }
}
