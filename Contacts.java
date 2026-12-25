import java.util.HashMap;

public class Contacts {
    public static void main(String[] args) {
        HashMap<String, String> contacts = new HashMap<>();
        contacts.put("Vijayan", "012-3456789");
        contacts.put("Ahmad", "013-1112222");
        contacts.put("Mei", "014-3334444");

        System.out.println("Welcome to Vijayan Contact Book");
        System.out.println("Total: " + contacts.size());
        System.out.println("Vijayan: " + contacts.get("Vijayan"));
        System.out.println("Mei: " + contacts.get("Mei"));
        System.out.println("Ali exists? " + contacts.containsKey("Ali"));
        System.out.println("Ali: " + contacts.get("Ali"));
    }
}
