package kfa.util;

import java.util.HashMap;
import java.util.Map;

/**
 * BorrowReportUtils — Level 2, Section D3.
 * Builds a frequency count of titles borrowed over a semester and reports
 * the single most-borrowed title.
 */
public class BorrowReportUtils {

    /** Counts how many times each title appears in borrowLog, using getOrDefault(). */
    public static HashMap<String, Integer> buildBorrowFrequency(String[] borrowLog) {
        HashMap<String, Integer> borrowFrequency = new HashMap<>();
        for (String title : borrowLog) {
            borrowFrequency.put(title, borrowFrequency.getOrDefault(title, 0) + 1);
        }
        return borrowFrequency;
    }

    /** Scans the map and prints the single most-borrowed title and its count. */
    public static void printMostBorrowed(HashMap<String, Integer> borrowFrequency) {
        String topTitle = null;
        int topCount = -1;
        for (Map.Entry<String, Integer> entry : borrowFrequency.entrySet()) {
            if (entry.getValue() > topCount) {
                topCount = entry.getValue();
                topTitle = entry.getKey();
            }
        }
        System.out.println("Most-borrowed title: " + topTitle + " (" + topCount + " times)");
    }
}
