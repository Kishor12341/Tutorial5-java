package kfa.util;

/**
 * ShelfUtils — Level 2, Section B1.
 * Models the physical library as a String[5][10] grid of shelves/slots
 * holding ISBNs ("" means the slot is empty).
 */
public class ShelfUtils {

    public static final int SHELVES = 5;
    public static final int SLOTS_PER_SHELF = 10;

    /** Creates a fresh, fully-empty shelf grid. */
    public static String[][] createShelves() {
        String[][] shelves = new String[SHELVES][SLOTS_PER_SHELF];
        for (String[] shelf : shelves) {
            java.util.Arrays.fill(shelf, "");
        }
        return shelves;
    }

    /**
     * Places the ISBN in the first empty ("") slot found, scanning shelf by
     * shelf, then slot by slot within each shelf. Returns {shelfIndex, slotIndex},
     * or {-1, -1} if the grid is completely full.
     */
    public static int[] placeOnShelf(String[][] shelves, String isbn) {
        for (int shelf = 0; shelf < shelves.length; shelf++) {
            for (int slot = 0; slot < shelves[shelf].length; slot++) {
                if (shelves[shelf][slot].isEmpty()) {
                    shelves[shelf][slot] = isbn;
                    return new int[]{shelf, slot};
                }
            }
        }
        return new int[]{-1, -1};
    }

    /** Prints the grid in a readable row-by-row layout. */
    public static void printShelves(String[][] shelves) {
        for (int shelf = 0; shelf < shelves.length; shelf++) {
            StringBuilder row = new StringBuilder("Shelf " + (shelf + 1) + ": ");
            for (int slot = 0; slot < shelves[shelf].length; slot++) {
                String value = shelves[shelf][slot].isEmpty() ? "[ empty ]" : "[" + shelves[shelf][slot] + "]";
                row.append(value).append(" ");
            }
            System.out.println(row.toString().trim());
        }
    }
}
