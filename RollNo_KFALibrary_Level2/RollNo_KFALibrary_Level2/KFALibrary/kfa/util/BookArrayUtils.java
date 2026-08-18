package kfa.util;

import kfa.model.Book;

/**
 * BookArrayUtils — Level 2, Section B2.
 * Plain array scans/edits: no Arrays.sort, no Collections.
 */
public class BookArrayUtils {

    /** Linear scan for the priciest Book in the array. */
    public static Book findMostExpensive(Book[] books) {
        if (books == null || books.length == 0) {
            return null;
        }
        Book mostExpensive = books[0];
        for (int i = 1; i < books.length; i++) {
            if (books[i].getPrice() > mostExpensive.getPrice()) {
                mostExpensive = books[i];
            }
        }
        return mostExpensive;
    }

    /** Reverses the array's element order in place using a swap + temp variable. */
    public static void reverseInPlace(Book[] books) {
        int left = 0;
        int right = books.length - 1;
        while (left < right) {
            Book temp = books[left];
            books[left] = books[right];
            books[right] = temp;
            left++;
            right--;
        }
    }
}
