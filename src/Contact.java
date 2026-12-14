import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Contact {
    private String name;
    private String email;
    private String phone;

    public Contact(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }


    public String toJson() {
        return "  {\"name\": \"" + escape(name) + "\", "
                + "\"email\": \"" + escape(email) + "\", "
                + "\"phone\": \"" + escape(phone) + "\"}";
    }


    private static String escape(String text) {
        return text.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    public static void saveToFile(ArrayList<Contact> contacts, String fileName) {
        StringBuilder json = new StringBuilder("[\n");
        for (int i = 0; i < contacts.size(); i++) {
            json.append(contacts.get(i).toJson());
            if (i < contacts.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        json.append("]\n");

        try {
            Files.writeString(Path.of(fileName), json.toString());
        } catch (IOException e) {
            IO.println("Kunde inte spara till filen: " + e.getMessage());
        }
    }


    public static void loadFromFile(ArrayList<Contact> contacts, String fileName) {
        Path path = Path.of(fileName);
        if (!Files.exists(path)) {
            return;
        }

        String json;
        try {
            json = Files.readString(path);
        } catch (IOException e) {
            IO.println("Kunde inte läsa filen: " + e.getMessage());
            return;
        }

        List<String> items = new ArrayList<>();
        int i = 0;
        while (i < json.length()) {
            char c = json.charAt(i);

            if (c == '{') {
                items.clear();
            } else if (c == '}') {
                addContactFromItems(contacts, items);
            } else if (c == '"') {
                StringBuilder text = new StringBuilder();
                i++;
                while (i < json.length() && json.charAt(i) != '"') {
                    char ch = json.charAt(i);
                    if (ch == '\\' && i + 1 < json.length()) {
                        i++;
                        ch = json.charAt(i);
                    }
                    text.append(ch);
                    i++;
                }
                items.add(text.toString());
            }
            i++;
        }
    }

    private static void addContactFromItems(ArrayList<Contact> contacts, List<String> items) {
        String name = "";
        String email = "";
        String phone = "";

        for (int j = 0; j + 1 < items.size(); j += 2) {
            String key = items.get(j);
            String value = items.get(j + 1);
            if (key.equals("name")) {
                name = value;
            } else if (key.equals("email")) {
                email = value;
            } else if (key.equals("phone")) {
                phone = value;
            }
        }

        if (!name.isBlank()) {
            contacts.add(new Contact(name, email, phone));
        }
    }
}