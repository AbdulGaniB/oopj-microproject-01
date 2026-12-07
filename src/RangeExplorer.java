/**
 * RangeExplorer - scans a range of numbers and lists the ones that have
 * a chosen property. It reuses NumberAnalyzer for every check.
 */
public class RangeExplorer {

    public static final long MAX_RANGE_SIZE = 100_000;   // keeps the scan quick

    private final long start;
    private final long end;

    public RangeExplorer(long start, long end) {
        this.start = start;
        this.end = end;
    }

    /** Lists the primes, perfect, Armstrong and palindrome numbers in the range. */
    public void printSpecialNumbers() {
        System.out.println();
        System.out.println("Special numbers from " + start + " to " + end + ":");
        printMatches("Prime", 1);
        printMatches("Perfect", 2);
        printMatches("Armstrong", 3);
        printMatches("Palindrome", 4);
    }

    /** Prints every number in the range that has the property with the given code. */
    private void printMatches(String name, int propertyCode) {
        int count = 0;
        String list = "";
        for (long n = start; n <= end; n++) {
            NumberAnalyzer a = new NumberAnalyzer(n);
            boolean matches;
            switch (propertyCode) {
                case 1:  matches = a.isPrime();      break;
                case 2:  matches = a.isPerfect();    break;
                case 3:  matches = a.isArmstrong();  break;
                default: matches = a.isPalindrome(); break;
            }
            if (matches) {
                count++;
                if (count <= 25) {                // show the first 25, then just count
                    list += (count > 1 ? ", " : "") + n;
                }
            }
        }
        String more = (count > 25) ? " ... (" + (count - 25) + " more)" : "";
        System.out.println("  " + pad(name, 11) + "(" + count + "): "
                + (count == 0 ? "none" : list + more));
    }

    private static String pad(String text, int width) {
        String result = text;
        while (result.length() < width) {
            result += " ";
        }
        return result;
    }
}
