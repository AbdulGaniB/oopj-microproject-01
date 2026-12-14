import java.util.Scanner;

public class Main {
    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("**************************************************");
        System.out.println("          NUMBER PROPERTY EXPLORER");
        System.out.println("   Prime | Composite | Perfect | Armstrong |");
        System.out.println("   Palindrome | Factors");
        System.out.println("**************************************************");

        int choice;
        do {
            printMenu();
            choice = (int) readLong("Enter your choice: ", 0, 3);
            switch (choice) {
                case 1:  exploreOneNumber(); break;
                case 2:  exploreRange();     break;
                case 3:  runDemo();          break;
                default: System.out.println("\nThank you for using Number Property Explorer!");
            }
        } while (choice != 0);
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("---------------- MENU ----------------");
        System.out.println("  1. Explore a number");
        System.out.println("  2. Find special numbers in a range");
        System.out.println("  3. Demo with well-known numbers");
        System.out.println("  0. Exit");
        System.out.println("--------------------------------------");
    }

    private static void exploreOneNumber() {
        long n = readLong("Enter a number (0 to " + NumberAnalyzer.MAX_VALUE + "): ",
                0, NumberAnalyzer.MAX_VALUE);
        new PropertyReport(new NumberAnalyzer(n)).print();
    }

    private static void exploreRange() {
        long start = readLong("Enter start of range: ", 0, NumberAnalyzer.MAX_VALUE);
        long end = readLong("Enter end of range  : ", 0, NumberAnalyzer.MAX_VALUE);
        if (start > end) {
            long temp = start;
            start = end;
            end = temp;
            System.out.println("(Start was larger than end, so they were swapped.)");
        }
        if (end - start + 1 > RangeExplorer.MAX_RANGE_SIZE) {
            System.out.println("Range too large. Please use at most "
                    + RangeExplorer.MAX_RANGE_SIZE + " numbers.");
            return;
        }
        new RangeExplorer(start, end).printSpecialNumbers();
    }

    private static void runDemo() {
        long[] samples = {0, 1, 2, 6, 7, 28, 121, 153, 370, 496, 9474, 12321, 8128};
        System.out.println();
        System.out.println("Demo - one-line summary for each sample number:");
        for (long n : samples) {
            System.out.println("  " + new PropertyReport(new NumberAnalyzer(n)).summary());
        }
    }

    private static long readLong(String prompt, long min, long max) {
        while (true) {
            System.out.print(prompt);
            if (!SC.hasNextLine()) {
                System.out.println("\nNo more input. Exiting.");
                System.exit(0);
            }
            String text = SC.nextLine().trim();
            if (!isWholeNumber(text)) {
                System.out.println("  Invalid input '" + text + "'. Please enter a whole number.");
                continue;
            }
            if (text.length() > 13) {
                System.out.println("  Out of range. Enter a value between " + min + " and " + max + ".");
                continue;
            }
            long value = Long.parseLong(text);
            if (value < min || value > max) {
                System.out.println("  Out of range. Enter a value between " + min + " and " + max + ".");
                continue;
            }
            return value;
        }
    }

    private static boolean isWholeNumber(String text) {
        if (text.isEmpty() || text.equals("-")) {
            return false;
        }
        int startIndex = (text.charAt(0) == '-') ? 1 : 0;
        for (int i = startIndex; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
