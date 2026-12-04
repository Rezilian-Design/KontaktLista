import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Contact> contacts = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    addContact(contacts, scanner);
                    break;
                case 2:
                    System.out.println("Inte klart än");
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


    public static void printMenu() {
        System.out.println("1. Lägg till kontakt");
        System.out.println("2. Visa alla kontakter");
        System.out.println("0. Avsluta");
    }
    public static void addContact(ArrayList<Contact> contacts, Scanner scanner) {
        System.out.print("Namn: ");
        String name = scanner.nextLine();
              if (name.isBlank()) {
              System.out.println("Namnet får inte vara tomt!");
              return; }

        System.out.print("E-post: ");
        String email = scanner.nextLine();

        System.out.print("Telefon: ");
       String phone = scanner.nextLine();

       Contact newContact = new Contact(name, email, phone);


        // 4. skapa ett Contact-objekt med new Contact(...)
        // 5. lägg till objektet i listan med contacts.add(...)
        // 6. skriv ut en bekräftelse
    }
}