package kfa.util;

import kfa.model.LibraryItem;

/**
 * TextUtils — Level 2, Section A.
 * A1: sanitizeTitle() cleans messy raw title input.
 * A2: generateReceiptText() + the == vs .equals() demo.
 */
public class TextUtils {

    /**
     * A1: Trims outer whitespace, collapses internal runs of spaces into one,
     * and converts to Title Case — first letter of every word capitalised,
     * everything else lowercase. Built only from split()/trim()/substring()/
     * toUpperCase()/toLowerCase() and a loop, no regex.
     */
    public static String sanitizeTitle(String raw) {
        if (raw == null) {
            return "";
        }

        String trimmed = raw.trim();
        // split() on one-or-more-spaces would need regex, so instead we split on
        // single spaces and simply skip any empty tokens produced by runs of spaces.
        String[] words = trimmed.split(" ");

        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (word.isEmpty()) {
                continue; // this is what "collapses" multiple spaces into one
            }
            if (result.length() > 0) {
                result.append(" ");
            }
            String lower = word.toLowerCase();
            String capitalised = lower.substring(0, 1).toUpperCase() + lower.substring(1);
            result.append(capitalised);
        }
        return result.toString();
    }

    /**
     * A2: Builds a multi-line formatted receipt using StringBuilder.
     */
    public static String generateReceiptText(String memberName, LibraryItem item) {
        StringBuilder sb = new StringBuilder();
        sb.append("---------------------------------\n");
        sb.append("        KFA PUBLIC LIBRARY       \n");
        sb.append("---------------------------------\n");
        sb.append("Member : ").append(memberName).append("\n");
        sb.append("Item   : ").append(item.getTitle()).append("\n");
        sb.append("ISBN   : ").append(item.getIsbn()).append("\n");
        sb.append("Due    : [due date placeholder]\n");
        sb.append("---------------------------------\n");
        return sb.toString();
    }

    /**
     * A2: Demonstrates the == vs .equals() trap on two ISBN strings that hold
     * the same characters but are deliberately different objects in memory.
     */
    public static void demoIsbnEquality() {
        String isbnLiteral = "9789351709809";
        String isbnFromNew = new String("9789351709809"); // forces a separate heap object

        System.out.println("isbnLiteral == isbnFromNew   -> " + (isbnLiteral == isbnFromNew));
        System.out.println("isbnLiteral.equals(isbnFromNew) -> " + isbnLiteral.equals(isbnFromNew));
    }
    // Explanation: == compares object REFERENCES (memory addresses), and new String(...)
    // deliberately creates a brand-new object on the heap even though its characters are
    // identical to the literal, so isbnLiteral == isbnFromNew is false. .equals() is
    // overridden by String to compare the actual character contents instead, so it
    // correctly returns true. Two ISBN strings should always be compared with .equals(),
    // because what matters to the library system is whether the ISBN VALUE matches, not
    // whether both variables happen to point at the same object in memory.
}
