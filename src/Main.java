import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Contact> contacts = new ArrayList<>();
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
                case 0:
                    System.out.println("Avslutar..!");
                    running = false;
                    break;
                default:
                    System.out.println("Okänt val");
            }
        }
    }

    public static void clearScreen() {
        IO.println();
        IO.print("\u001B[H\u001B[2J");
        IO.println();
    }
    public static void printMenu() {
        clearScreen();
        IO.println("===========Kontaktlista=========");
        IO.println("||   1. Lägg till kontakt     ||");
        IO.println("||   2. Visa alla kontakter   ||");
        IO.println("||   0. Spara och Avsluta     ||");
        IO.println("================================");
        IO.println();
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
        System.out.print("Namn: ");
        String name = scanner.nextLine();
        if (name.isBlank()) {
            System.out.println("Namnet får inte vara tomt!");
            return;
        }

        System.out.print("E-post: ");
        String email = scanner.nextLine();

        System.out.print("Telefon: ");
        String phone = scanner.nextLine();

        Contact newContact = new Contact(name, email, phone);
        contacts.add(newContact);
        System.out.println("Kontakten sparades.");
    }

    public static void showAllContacts(ArrayList<Contact> contacts) {
        if (contacts.isEmpty()) {
            System.out.println("Lägg till kontakter för att se listan");
            return;
        }

        for (int i = 0; i < contacts.size(); i++) {
            Contact contact = contacts.get(i);
            System.out.println((i + 1) + ". " + contact.getName());
            System.out.println("   E-post: " + contact.getEmail());
            System.out.println("   Telefon: " + contact.getPhone());
        }
    }
}
