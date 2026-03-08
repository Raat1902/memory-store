import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        DocumentStore store = new DocumentStore();

        while (true) {
            System.out.println("\n1) Insert Document");
            System.out.println("2) Find Document");
            System.out.println("3) Print All");
            System.out.println("0) Exit");
            System.out.print("Choice: ");

            String choiceLine = in.nextLine().trim();
            int choice = parseIntOrMinus1(choiceLine);

            if (choice == 0) {
                System.out.println("Goodbye!");
                break;
            }

            if (choice == 1) {
                System.out.print("Enter document ID: ");
                String id = in.nextLine().trim();
                if (id.isEmpty()) {
                    System.out.println("ID cannot be empty.");
                    continue;
                }

                System.out.println("Enter key:value pairs (comma separated). Example:");
                System.out.println("name:Rania,age:18,city:Vancouver");
                System.out.print("> ");
                String input = in.nextLine();

                Map<String, String> doc = DocumentParser.parseKeyValuePairs(input);
                store.insert(id, doc);

            } else if (choice == 2) {
                System.out.print("Enter key to search: ");
                String key = in.nextLine().trim().toLowerCase(Locale.ROOT);
                if (key.isEmpty()) {
                    System.out.println("Key cannot be empty.");
                    continue;
                }

                System.out.print("Enter value to search: ");
                String value = in.nextLine().trim();
                store.find(key, value);

            } else if (choice == 3) {
                store.printAll();

            } else {
                System.out.println("Invalid choice.");
            }
        }

        in.close();
    }

    private static int parseIntOrMinus1(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}