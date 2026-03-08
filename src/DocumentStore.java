import java.util.LinkedHashMap;
import java.util.Map;

public class DocumentStore {
    private final Map<String, Map<String, String>> database = new LinkedHashMap<>();

    public void insert(String id, Map<String, String> document) {
        database.put(id, new LinkedHashMap<>(document));
        System.out.println("Inserted document with ID: " + id);
    }

    public void find(String key, String value) {
        System.out.println("Finding documents where " + key + " = " + value + ":");
        boolean found = false;

        for (Map.Entry<String, Map<String, String>> entry : database.entrySet()) {
            String id = entry.getKey();
            Map<String, String> doc = entry.getValue();

            String v = doc.get(key);
            if (v != null && v.equals(value)) {
                System.out.print("ID: " + id + " -> ");
                printDocInline(doc);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching documents found.");
        }
    }

    public void printAll() {
        System.out.println("All documents:");
        if (database.isEmpty()) {
            System.out.println("(none)");
            return;
        }

        for (Map.Entry<String, Map<String, String>> entry : database.entrySet()) {
            System.out.print("ID: " + entry.getKey() + " -> ");
            printDocInline(entry.getValue());
        }
    }

    private void printDocInline(Map<String, String> doc) {
        for (Map.Entry<String, String> kv : doc.entrySet()) {
            System.out.print(kv.getKey() + ":" + kv.getValue() + " ");
        }
        System.out.println();
    }
}