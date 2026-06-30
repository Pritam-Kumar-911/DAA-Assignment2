import java.util.*;

public class Question2 {

    static final int NO_OF_CHARS = 256;

    public static void main(String[] args) {
        String text = "Insertion sort typically has a smaller constant factor than merge sort";
        String pattern = "sort";

        search(text, pattern);
    }

    // Builds the bad character heuristic table:
    // stores the last index of each character in the pattern
    static int[] buildBadCharTable(String pattern) {
        int[] badChar = new int[NO_OF_CHARS];
        Arrays.fill(badChar, -1); // -1 means character not in pattern

        for (int i = 0; i < pattern.length(); i++) {
            badChar[pattern.charAt(i)] = i;
        }
        return badChar;
    }

    static void search(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();
        int[] badChar = buildBadCharTable(pattern);

        List<Integer> matches = new ArrayList<>();
        int shift = 0; // shift of the pattern with respect to text
        int comparisons = 0;
        int shiftCount = 0;

        System.out.println("Text    : " + text);
        System.out.println("Pattern : " + pattern);
        System.out.println("Text length = " + n + ", Pattern length = " + m);
        System.out.println("\n--- Matching Process ---");

        while (shift <= (n - m)) {
            int j = m - 1; // start comparing from rightmost pattern char

            // Compare pattern with text right-to-left
            while (j >= 0 && pattern.charAt(j) == text.charAt(shift + j)) {
                comparisons++;
                j--;
            }

            if (j < 0) {
                // Full match found
                comparisons++; // account for the last successful char compare
                matches.add(shift);
                System.out.println("Match found at index " + shift);

                // Shift pattern to continue searching after the match.
                // Use bad char rule based on the char after the pattern (if any).
                int nextChar = (shift + m < n) ? text.charAt(shift + m) : -1;
                int bcShift = m - badChar[nextChar == -1 ? 0 : nextChar];
                shift += (bcShift > 0) ? bcShift : 1;
            } else {
                comparisons++; // count the mismatching comparison
                char badCharacter = text.charAt(shift + j);
                int lastOccurrence = badChar[badCharacter];

                int bcShift = j - lastOccurrence;
                shift += Math.max(1, bcShift);
            }
            shiftCount++;
        }

        System.out.println("\n--- Result ---");
        if (matches.isEmpty()) {
            System.out.println("Pattern not found in text.");
        } else {
            System.out.println("Pattern found at indexes: " + matches);
        }
        System.out.println("Total shifts performed   : " + shiftCount);
        System.out.println("Total character comparisons: " + comparisons);
    }
}