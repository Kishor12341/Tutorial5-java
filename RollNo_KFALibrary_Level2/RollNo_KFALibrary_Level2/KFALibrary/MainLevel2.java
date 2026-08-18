import kfa.model.*;
import kfa.service.BorrowingSystem;
import kfa.service.Catalogue;
import kfa.service.IsbnIndex;
import kfa.util.*;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * MainLevel2 — drives today's Sections A-D (Java Collections Framework).
 * Kept separate from last week's Main.java / Level 1 sections so both
 * tutorials still run side by side from the same project.
 */
public class MainLevel2 {

    public static void main(String[] args) {
        sectionA();
        sectionB();
        Catalogue catalogue = sectionC();
        sectionD(catalogue);
    }

    // ---------------------------------------------------------------
    // SECTION A — sanitizeTitle() and the == trap
    // ---------------------------------------------------------------
    private static void sectionA() {
        System.out.println("\n===== LEVEL 2 - SECTION A: Data Cleaning & Receipts =====");

        System.out.println("-- A1: sanitizeTitle() --");
        String[] messyTitles = {
                "   the GREAT gatsby   ",
                "harry    potter  and the   goblet OF fire",
                "  1984   "
        };
        for (String raw : messyTitles) {
            System.out.println("\"" + raw + "\" -> \"" + TextUtils.sanitizeTitle(raw) + "\"");
        }

        System.out.println("\n-- A2: Receipt + == vs .equals() --");
        Book demoBook = new Book("The Great Gatsby", "F. Scott Fitzgerald", "B101", 450.00);
        System.out.println(TextUtils.generateReceiptText("Aarav Shrestha", demoBook));
        TextUtils.demoIsbnEquality();
        System.out.println("Explanation: == compares references, new String(...) makes a distinct");
        System.out.println("object, so == is false while .equals() correctly compares content and is true.");
    }

    // ---------------------------------------------------------------
    // SECTION B — shelf grid + array scans
    // ---------------------------------------------------------------
    private static void sectionB() {
        System.out.println("\n===== LEVEL 2 - SECTION B: Shelf Grid & Array Scans =====");

        System.out.println("-- B1: Shelf grid --");
        String[][] shelves = ShelfUtils.createShelves();
        String[] isbnsToPlace = {"B101", "B102", "B103", "M001", "D001"};
        for (String isbn : isbnsToPlace) {
            int[] position = ShelfUtils.placeOnShelf(shelves, isbn);
            System.out.println("Placed " + isbn + " at shelf " + position[0] + ", slot " + position[1]);
        }
        ShelfUtils.printShelves(shelves);

        System.out.println("\n-- B2: findMostExpensive() / reverseInPlace() --");
        Book[] books = {
                new Book("Atomic Habits", "James Clear", "B201", 877.00),
                new Book("The Fatal Shore", "Robert Hughes", "B202", 354.00),
                new Book("Sapiens", "Yuval Noah Harari", "B203", 999.50),
                new Book("Shiva the God", "Devdutt Pattanaik", "B204", 199.00),
                new Book("Clean Code", "Robert Martin", "B205", 650.00)
        };
        System.out.println("Most expensive: " + BookArrayUtils.findMostExpensive(books));

        System.out.print("Before reverse: ");
        printBookTitles(books);
        BookArrayUtils.reverseInPlace(books);
        System.out.print("After reverse:  ");
        printBookTitles(books);
    }

    private static void printBookTitles(Book[] books) {
        StringBuilder sb = new StringBuilder();
        for (Book b : books) {
            sb.append(b.getTitle()).append(" | ");
        }
        System.out.println(sb.toString());
    }

    // ---------------------------------------------------------------
    // SECTION C — migrate to ArrayList, sort, undo removal
    // ---------------------------------------------------------------
    private static Catalogue sectionC() {
        System.out.println("\n===== LEVEL 2 - SECTION C: ArrayList Catalogue =====");

        Catalogue catalogue = new Catalogue();
        catalogue.addItem(new Book("Atomic Habits", "James Clear", "B201", 877.00));
        catalogue.addItem(new Book("The Fatal Shore", "Robert Hughes", "B202", 354.00));
        catalogue.addItem(new Magazine("Time Magazine", "M201", 150.00, "08-2026"));
        catalogue.addItem(new DVD("Interstellar", "D201", 550.00, 169));
        catalogue.addItem(new Book("Sapiens", "Yuval Noah Harari", "B203", 999.50));

        System.out.println("-- C1: search 'time' --");
        for (LibraryItem item : catalogue.searchByTitle("time")) {
            System.out.println("  " + item);
        }

        System.out.println("\n-- C2: sorted by price --");
        catalogue.sortByPriceAscending();
        catalogue.printCatalogue("By price ascending");

        System.out.println("\n-- C2: sorted by title --");
        catalogue.sortByTitleAlphabetically();
        catalogue.printCatalogue("By title A-Z");

        System.out.println("\n-- C3: remove + undo --");
        boolean removed = catalogue.removeItem("M201");
        System.out.println("Removed M201? " + removed);
        catalogue.printCatalogue("After removal");
        catalogue.undoRemove();
        catalogue.printCatalogue("After undo");

        // Try undoing again with nothing left in history
        catalogue.undoRemove();

        return catalogue;
    }

    // ---------------------------------------------------------------
    // SECTION D — HashSet double-borrow guard, HashMap lookups
    // ---------------------------------------------------------------
    private static void sectionD(Catalogue catalogue) {
        System.out.println("\n===== LEVEL 2 - SECTION D: HashSet & HashMap =====");

        System.out.println("-- D1: HashSet borrow guard --");
        BorrowingSystem borrowingSystem = new BorrowingSystem();
        System.out.println("Borrow B201 -> " + borrowingSystem.borrow("B201"));       // normal borrow
        System.out.println("Borrow B201 again -> " + borrowingSystem.borrow("B201")); // double-borrow attempt
        borrowingSystem.returnBook("B201");
        System.out.println("Returned B201. Currently borrowed? " + borrowingSystem.isBorrowed("B201"));

        System.out.println("\n-- D2: HashMap ISBN index --");
        IsbnIndex isbnIndex = new IsbnIndex();
        for (LibraryItem item : catalogue.getItems()) {
            if (item instanceof Book) {
                isbnIndex.index((Book) item);
            }
        }
        Book found = isbnIndex.findByIsbn("B203");
        System.out.println("findByIsbn(\"B203\") -> " + found);

        System.out.println("\n-- D3: Most-borrowed report --");
        String[] borrowLog = {
                "Atomic Habits", "Sapiens", "Atomic Habits", "Clean Code",
                "Sapiens", "Atomic Habits", "The Fatal Shore", "Sapiens"
        };
        HashMap<String, Integer> borrowFrequency = BorrowReportUtils.buildBorrowFrequency(borrowLog);
        System.out.println("Frequencies: " + borrowFrequency);
        BorrowReportUtils.printMostBorrowed(borrowFrequency);
    }
}
