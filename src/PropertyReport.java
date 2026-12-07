/**
 * PropertyReport - turns the results of a NumberAnalyzer into a clean summary.
 * Keeping the printing separate from the checking makes each class do one job.
 */
public class PropertyReport {

    private static final int MAX_FACTORS_SHOWN = 60;   // keep very long factor lists readable

    private final NumberAnalyzer analyzer;

    public PropertyReport(NumberAnalyzer analyzer) {
        this.analyzer = analyzer;
    }

    /** Prints the full report for the number. */
    public void print() {
        long n = analyzer.getNumber();
        String line = "==================================================";

        System.out.println();
        System.out.println(line);
        System.out.println("  PROPERTY REPORT FOR " + n);
        System.out.println(line);

        // Basic facts
        System.out.println("  Digits         : " + analyzer.countDigits());
        System.out.println("  Sum of digits  : " + analyzer.sumOfDigits());
        System.out.println("  Reverse        : " + analyzer.reverse());
        System.out.println("  Even / Odd     : " + (analyzer.isEven() ? "Even" : "Odd"));
        System.out.println();

        // Each property on its own line with YES / NO
        System.out.println("  Prime          : " + yesNo(analyzer.isPrime()));
        System.out.println("  Composite      : " + yesNo(analyzer.isComposite()));
        if (n < 2) {
            System.out.println("                   (" + n + " is neither prime nor composite)");
        }
        System.out.println("  Perfect        : " + yesNo(analyzer.isPerfect()) + perfectNote());
        System.out.println("  Armstrong      : " + yesNo(analyzer.isArmstrong()) + armstrongNote());
        System.out.println("  Palindrome     : " + yesNo(analyzer.isPalindrome())
                + "  (reverse is " + analyzer.reverse() + ")");
        System.out.println();

        printFactors();

        System.out.println();
        System.out.println("  SUMMARY: " + summary());
        System.out.println(line);
    }

    /** Builds one sentence listing every property the number has. */
    public String summary() {
        long n = analyzer.getNumber();
        String result = "";
        int found = 0;

        if (analyzer.isPrime())      { result += (found++ > 0 ? ", " : "") + "Prime"; }
        if (analyzer.isComposite())  { result += (found++ > 0 ? ", " : "") + "Composite"; }
        if (analyzer.isPerfect())    { result += (found++ > 0 ? ", " : "") + "Perfect"; }
        if (analyzer.isArmstrong())  { result += (found++ > 0 ? ", " : "") + "Armstrong"; }
        if (analyzer.isPalindrome()) { result += (found++ > 0 ? ", " : "") + "Palindrome"; }

        if (found == 0) {
            return n + " has none of the listed special properties.";
        }
        return n + " is " + result + " (" + found + " of 5 properties).";
    }

    private void printFactors() {
        long n = analyzer.getNumber();
        if (n == 0) {
            System.out.println("  Factors        : every non-zero integer divides 0");
            return;
        }
        long[] factors = analyzer.getFactors();
        System.out.println("  Factor count   : " + factors.length);
        System.out.print("  Factors        : ");
        int shown = Math.min(factors.length, MAX_FACTORS_SHOWN);
        for (int i = 0; i < shown; i++) {
            System.out.print(factors[i]);
            if (i < shown - 1) {
                System.out.print(", ");
            }
            if ((i + 1) % 10 == 0 && i < shown - 1) {
                System.out.print("\n                   ");   // wrap every 10 factors
            }
        }
        if (factors.length > shown) {
            System.out.print(" ... (" + (factors.length - shown) + " more)");
        }
        System.out.println();
    }

    private String perfectNote() {
        long n = analyzer.getNumber();
        if (n < 2) {
            return "";
        }
        long sum = analyzer.sumOfProperDivisors();
        String kind = (sum == n) ? "equal" : (sum > n ? "abundant" : "deficient");
        return "  (proper divisors add up to " + sum + ", " + kind + ")";
    }

    private String armstrongNote() {
        return "  (" + analyzer.countDigits() + "-digit check)";
    }

    private static String yesNo(boolean value) {
        return value ? "YES" : "NO";
    }
}
