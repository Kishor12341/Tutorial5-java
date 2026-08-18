package kfa.service;

import kfa.model.LibraryItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Catalogue — Level 2, Section C.
 * C1: ArrayList-backed catalogue replacing the old fixed-size array.
 * C2: Comparator-based sorting (by price, then by title).
 * C3: removalHistory lets the most recent removal be undone.
 */
public class Catalogue {

    private final ArrayList<LibraryItem> catalogue = new ArrayList<>();
    private final ArrayList<LibraryItem> removalHistory = new ArrayList<>();

    public ArrayList<LibraryItem> getItems() {
        return catalogue;
    }

    // ---- C1 ----
    public void addItem(LibraryItem item) {
        catalogue.add(item);
    }

    /** Removes the item with the given ISBN. Returns true if something was actually removed. */
    public boolean removeItem(String isbn) {
        for (int i = 0; i < catalogue.size(); i++) {
            if (catalogue.get(i).getIsbn().equals(isbn)) {
                LibraryItem removed = catalogue.remove(i);
                removalHistory.add(removed); // C3: keep it so it can be undone
                return true;
            }
        }
        return false;
    }

    /** Case-insensitive substring search over titles. */
    public ArrayList<LibraryItem> searchByTitle(String keyword) {
        ArrayList<LibraryItem> matches = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();
        for (LibraryItem item : catalogue) {
            if (item.getTitle().toLowerCase().contains(lowerKeyword)) {
                matches.add(item);
            }
        }
        return matches;
    }

    // ---- C2 ----
    public void sortByPriceAscending() {
        Collections.sort(catalogue, new Comparator<LibraryItem>() {
            @Override
            public int compare(LibraryItem a, LibraryItem b) {
                return Double.compare(a.getPrice(), b.getPrice());
            }
        });
    }

    /** Same sort, done the second way: a lambda Comparator. */
    public void sortByTitleAlphabetically() {
        Collections.sort(catalogue, (a, b) -> a.getTitle().compareToIgnoreCase(b.getTitle()));
    }

    public void printCatalogue(String label) {
        System.out.println(label + ":");
        for (LibraryItem item : catalogue) {
            System.out.println("  " + item);
        }
    }

    // ---- C3 ----
    /** Pops the most recently removed item off removalHistory and re-adds it to the catalogue. */
    public void undoRemove() {
        if (removalHistory.isEmpty()) {
            System.out.println("Nothing to undo — removalHistory is empty.");
            return;
        }
        LibraryItem restored = removalHistory.remove(removalHistory.size() - 1);
        catalogue.add(restored);
        System.out.println("Undo successful — restored: " + restored.getTitle());
    }
}
