package kfa.service;

import kfa.model.Book;

import java.util.HashMap;

/**
 * IsbnIndex — Level 2, Section D2.
 * Maps every Book's ISBN directly to its Book object so lookups don't need
 * to scan the whole catalogue.
 */
public class IsbnIndex {

    private final HashMap<String, Book> isbnIndex = new HashMap<>();

    public void index(Book book) {
        isbnIndex.put(book.getIsbn(), book);
    }

    /** O(1) average-case lookup via the map's hash table, instead of an O(n) ArrayList scan. */
    public Book findByIsbn(String isbn) {
        return isbnIndex.get(isbn);
    }
    // Why this is faster once the catalogue has thousands of items: an ArrayList
    // lookup has to walk item by item, comparing ISBNs one at a time, until it either
    // finds a match or reaches the end — O(n) work in the worst case. A HashMap instead
    // runs the ISBN through a hash function to jump almost directly to the bucket that
    // would hold it, so get() does a small, roughly constant amount of work (O(1) on
    // average) no matter how many thousands of books are in the index.
}
