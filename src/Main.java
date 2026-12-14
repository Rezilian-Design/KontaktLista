import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "contacts.json";

    public static void main(String[] args) {
        ArrayList<Contact> contacts = new ArrayList<>();
        Contact.loadFromFile(contacts, FILE_NAME);
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readChoice(scanner);
            switch (choice) {
                case 1:
                    addContact(contacts, scanner);
                    break;
                case 2:
                    showAllContacts(contacts);
                    break;
                case 3:
                    showContact(contacts, scanner);
                    break;
                case 4:
                    editContact(contacts, scanner);
                    break;
                case 5:
                    deleteContact(contacts, scanner);
                    break;
                case 0:
                    Contact.saveToFile(contacts, FILE_NAME);
                    IO.println("Kontakterna sparades. Avslutar...");
                    running = false;
                    break;
                default:
                    IO.println("Okänt val");
            }
        }
    }

    public static void printMenu() {
        IO.println();
        IO.println("===========Kontaktlista=========");
        IO.println("||   1. Lägg till kontakt     ||");
        IO.println("||   2. Visa alla kontakter   ||");
        IO.println("||   3. Visa en kontakt       ||");
        IO.println("||   4. Redigera kontakt      ||");
        IO.println("||   5. Ta bort kontakt       ||");
        IO.println("||   0. Spara och Avsluta     ||");
        IO.println("================================");
    }

    public static int readChoice(Scanner scanner) {
        String input = scanner.nextLine();
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void addContact(ArrayList<Contact> contacts, Scanner scanner) {
        IO.print("Namn: ");
        String name = scanner.nextLine();
        if (name.isBlank()) {
            IO.println("Namnet får inte vara tomt!");
            return;
        }

        IO.print("E-post: ");
        String email = scanner.nextLine();

        IO.print("Telefon: ");
        String phone = scanner.nextLine();

        Contact newContact = new Contact(name, email, phone);
        contacts.add(newContact);
        IO.println("Kontakten sparades.");
    }

    public static void showAllContacts(ArrayList<Contact> contacts) {
        if (contacts.isEmpty()) {
            IO.println("Lägg till kontakter för att se listan");
            return;
        }

        for (int i = 0; i < contacts.size(); i++) {
            Contact contact = contacts.get(i);
            IO.println((i + 1) + ". " + contact.getName());
            IO.println("   E-post: " + contact.getEmail());
            IO.println("   Telefon: " + contact.getPhone());
        }
    }

    public static int selectContactIndex(ArrayList<Contact> contacts, Scanner scanner) {
        if (contacts.isEmpty()) {
            IO.println("Det finns inga kontakter.");
            return -1;
        }

        showAllContacts(contacts);
        IO.print("Ange numret på kontakten: ");
        int number = readChoice(scanner);
        int index = number - 1;

        if (index < 0 || index >= contacts.size()) {
            IO.println("Kontakten finns inte.");
            return -1;
        }
        return index;
    }

    public static void showContact(ArrayList<Contact> contacts, Scanner scanner) {
        int index = selectContactIndex(contacts, scanner);
        if (index == -1) {
            return;
        }

        Contact contact = contacts.get(index);
        IO.println("----- Kontakt -----");
        IO.println("Namn:    " + contact.getName());
        IO.println("E-post:  " + contact.getEmail());
        IO.println("Telefon: " + contact.getPhone());
    }

    public static void deleteContact(ArrayList<Contact> contacts, Scanner scanner) {
        int index = selectContactIndex(contacts, scanner);
        if (index == -1) {
            return;
        }

        Contact removed = contacts.remove(index);
        IO.println(removed.getName() + " togs bort.");
    }

    public static void editContact(ArrayList<Contact> contacts, Scanner scanner) {
        int index = selectContactIndex(contacts, scanner);
        if (index == -1) {
            return;
        }

        Contact contact = contacts.get(index);
        IO.println("Lämna fältet tomt för att behålla nuvarande värde.");

        IO.print("Nytt namn (" + contact.getName() + "): ");
        String name = scanner.nextLine();
        if (!name.isBlank()) {
            contact.setName(name);
        }

        IO.print("Ny e-post (" + contact.getEmail() + "): ");
        String email = scanner.nextLine();
        if (!email.isBlank()) {
            contact.setEmail(email);
        }

        IO.print("Nytt telefonnummer (" + contact.getPhone() + "): ");
        String phone = scanner.nextLine();
        if (!phone.isBlank()) {
            contact.setPhone(phone);
        }

        IO.println("Kontakten uppdaterades.");
    }
}