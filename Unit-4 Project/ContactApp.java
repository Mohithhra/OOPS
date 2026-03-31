import java.util.*;

public class ContactApp {
    public static void main(String[] args) {
        ContactManager cm = new ContactManager();

        cm.addContact("Jara", "9876543210");
        cm.addContact("Alice", "9123456780");

        cm.displayAll();

        cm.searchContact("John");

        cm.deleteContact("Alice");

        cm.displayAll();
    }
}

class Contact {
    String name;
    String phone;

    Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    void display() {
        System.out.println("Name: " + name + ", Phone: " + phone);
    }
}

class ContactManager {
    ArrayList<Contact> contacts = new ArrayList<>();

    void addContact(String name, String phone) {
        contacts.add(new Contact(name, phone));
        System.out.println("Contact added!");
    }

    void searchContact(String name) {
        boolean found = false;

        for (Contact c : contacts) {
            if (c.name.equalsIgnoreCase(name)) {
                c.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Contact not found!");
        }
    }

    void deleteContact(String name) {
        Iterator<Contact> it = contacts.iterator();

        while (it.hasNext()) {
            Contact c = it.next();

            if (c.name.equalsIgnoreCase(name)) {
                it.remove();
                System.out.println("Contact deleted!");
                return;
            }
        }

        System.out.println("Contact not found!");
    }

    void displayAll() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }

        System.out.println("\nContact List:");
        for (Contact c : contacts) {
            c.display();
        }
    }
}