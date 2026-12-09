import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

/**
 * A simple console phonebook backed by a HashMap.
 *
 * Made by Pranav Arun
 */
public class PhoneBookHashMap {

    private static final String OUTPUT_FILE = "phonebook.txt";

    private static boolean isNameValid(String name) {
        if (!name.matches("^[a-zA-Z' -]+$")) {
            System.out.println("Invalid name! Use only letters, spaces, hyphens and apostrophes.");
            return false;
        }
        return true;
    }

    private static boolean isPhoneNumberValid(String phoneNumber) {
        // Only digits, spaces, dots, dashes, parentheses and an optional leading +
        boolean validChars = phoneNumber.matches("^\\+?[0-9\\s().-]+$");
        // Must contain between 7 and 15 digits (international standard length)
        int digits = phoneNumber.replaceAll("\\D", "").length();

        if (!validChars || digits < 7 || digits > 15) {
            System.out.println("Invalid phone number! Enter 7-15 digits (e.g. +971 50 123 4567).");
            return false;
        }
        return true;
    }

    private static void printMenu() {
        System.out.println("\n===== PHONEBOOK =====");
        System.out.println("1 - Add an entry");
        System.out.println("2 - View all entries");
        System.out.println("3 - Search for an entry by name");
        System.out.println("4 - Delete an entry");
        System.out.println("5 - View entries sorted by name");
        System.out.println("6 - Write entries to a file (" + OUTPUT_FILE + ")");
        System.out.println("7 - Exit");
        System.out.print("Your choice: ");
    }

    private static void addEntry(Scanner sc, Map<String, String> phonebook) {
        System.out.print("Enter a name: ");
        String name = sc.nextLine().trim();

        if (!isNameValid(name)) {
            return;
        }

        if (phonebook.containsKey(name)) {
            System.out.print("This name already exists! Replace the number? (y/n): ");
            String choice = sc.nextLine().trim();
            if (!choice.equalsIgnoreCase("y")) {
                System.out.println("Entry not changed.");
                return;
            }
        }

        System.out.print("Enter the phone number: ");
        String phoneNumber = sc.nextLine().trim();

        if (!isPhoneNumberValid(phoneNumber)) {
            return;
        }

        phonebook.put(name, phoneNumber);
        System.out.println("Entry saved.");
    }

    private static void viewAll(Map<String, String> phonebook) {
        if (phonebook.isEmpty()) {
            System.out.println("The phonebook is empty.");
            return;
        }
        for (Map.Entry<String, String> entry : phonebook.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    private static void searchEntry(Scanner sc, Map<String, String> phonebook) {
        System.out.print("Enter the name you want to search: ");
        String name = sc.nextLine().trim();

        String number = phonebook.get(name);
        if (number != null) {
            System.out.println("The phone number of " + name + " is: " + number);
        } else {
            System.out.println("No such name is found.");
        }
    }

    private static void deleteEntry(Scanner sc, Map<String, String> phonebook) {
        System.out.print("Enter the name you want to delete: ");
        String name = sc.nextLine().trim();

        if (phonebook.remove(name) != null) {
            System.out.println("The entry has been removed.");
        } else {
            System.out.println("No such name is found.");
        }
    }

    private static void viewSorted(Map<String, String> phonebook) {
        if (phonebook.isEmpty()) {
            System.out.println("The phonebook is empty.");
            return;
        }
        // Case-insensitive alphabetical order
        TreeMap<String, String> sorted = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        sorted.putAll(phonebook);

        for (Map.Entry<String, String> entry : sorted.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    private static void writeToFile(Map<String, String> phonebook) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(OUTPUT_FILE))) {
            for (Map.Entry<String, String> entry : phonebook.entrySet()) {
                pw.println(entry.getKey() + " : " + entry.getValue());
            }
            System.out.println("The entries were written to " + OUTPUT_FILE);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Map<String, String> phonebook = new HashMap<>();

        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                printMenu();

                if (!sc.hasNextLine()) {
                    break; // input closed (e.g. Ctrl+D)
                }
                String userAction = sc.nextLine().trim();

                switch (userAction) {
                    case "1": addEntry(sc, phonebook); break;
                    case "2": viewAll(phonebook); break;
                    case "3": searchEntry(sc, phonebook); break;
                    case "4": deleteEntry(sc, phonebook); break;
                    case "5": viewSorted(phonebook); break;
                    case "6": writeToFile(phonebook); break;
                    case "7":
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid option, please choose 1-7.");
                }
            }
        }
    }
}
