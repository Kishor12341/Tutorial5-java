package kfa.service;

import kfa.model.LibraryItem;
import kfa.exception.BookNotAvailableException;
import kfa.exception.ItemOverdueException;

/**
 * LibrarySystem handles the borrow/return workflow for any LibraryItem
 * (Book, Magazine, DVD — polymorphism means this class doesn't need to know which).
 */
public class LibrarySystem {

    public void borrowItem(LibraryItem item) throws BookNotAvailableException {
        if (!item.isAvailable()) {
            throw new BookNotAvailableException(item.getTitle() + " is currently on loan.");
        }
        item.setAvailable(false);
    }

    public void returnItem(LibraryItem item, int daysLate) throws ItemOverdueException {
        item.setAvailable(true); // the item comes back onto the shelf either way
        if (daysLate > 0) {
            throw new ItemOverdueException(daysLate);
        }
    }
}
