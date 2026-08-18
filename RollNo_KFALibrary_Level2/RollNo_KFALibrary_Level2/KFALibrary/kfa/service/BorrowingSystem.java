package kfa.service;

import java.util.HashSet;

/**
 * BorrowingSystem — Level 2, Section D1.
 * Tracks which ISBNs are currently out on loan using a HashSet so a
 * "double-borrow" mistake can be caught in O(1).
 */
public class BorrowingSystem {

    private final HashSet<String> currentlyBorrowed = new HashSet<>();

    /** Adds the ISBN to the set. Returns false without changing the set if it's already there. */
    public boolean borrow(String isbn) {
        if (currentlyBorrowed.contains(isbn)) {
            return false;
        }
        currentlyBorrowed.add(isbn);
        return true;
    }

    public void returnBook(String isbn) {
        currentlyBorrowed.remove(isbn);
    }

    public boolean isBorrowed(String isbn) {
        return currentlyBorrowed.contains(isbn);
    }
}
