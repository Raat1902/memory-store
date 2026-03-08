import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class DocumentParser {
    private DocumentParser() {}

    public static Map<String, String> parseKeyValuePairs(String input) {
        Map<String, String> result = new LinkedHashMap<>();
        if (input == null) return result;

        String trimmed = input.trim();
        if (trimmed.isEmpty()) return result;

        // format: key:value,key:value
        String[] pairs = trimmed.split(",", -1);
        for (String pair : pairs) {
            String p = pair.trim();
            if (p.isEmpty()) continue;

            int colon = p.indexOf(':');
            if (colon <= 0 || colon == p.length() - 1) {
                // skip invalid chunk
                continue;
            }

            String key = p.substring(0, colon).trim();
            String value = p.substring(colon + 1).trim();

            if (!key.isEmpty()) {
                result.put(key.toLowerCase(Locale.ROOT), value);
            }
        }

        return result;
    }
}