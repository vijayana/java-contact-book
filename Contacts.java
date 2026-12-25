import java.util.Scanner;
import java.util.HashMap;
import java.io.*;

public class Contacts {
    static HashMap<String, Contact> contacts = new HashMap<>();

    static void save() {
        try {
            PrintWriter out = new PrintWriter("contacts.txt");
            for (Contact c : contacts.values()) out.println(c.name + "," + c.phone + "," + c.email);
            out.close();
        } catch (IOException e) { System.out.println("Save error"); }
    }

    static void load() {
        try {
            BufferedReader in = new BufferedReader(new FileReader("contacts.txt"));
            String line;
            while ((line = in.readLine()) != null) {
                String[] p = line.split(",");
                contacts.put(p[0], new Contact(p[0], p[1], p[2]));
            }
            in.close();
        } catch (IOException e) { }
    }

    public static void main(String[] args) {
        load();
        Scanner sc = new Scanner(System.in);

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
                save();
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
                boolean deleted = contacts.remove(name) != null;
                if (deleted) save();
                System.out.println(deleted ? "Deleted: " + name : "Not found: " + name);
            } else if (choice == 5) {
                System.out.println("Bye");
                break;
            } else System.out.println("Invalid choice");
        }
        sc.close();
    }
}
