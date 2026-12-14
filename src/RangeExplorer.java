public class RangeExplorer {
    public static final long MAX_RANGE_SIZE = 100_000;

    private final long start;
    private final long end;

    public RangeExplorer(long start, long end) {
        this.start = start;
        this.end = end;
    }

    public void printSpecialNumbers() {
        System.out.println();
        System.out.println("Special numbers from " + start + " to " + end + ":");
        printMatches("Prime", 1);
        printMatches("Perfect", 2);
        printMatches("Armstrong", 3);
        printMatches("Palindrome", 4);
    }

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
                if (count <= 25) {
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
