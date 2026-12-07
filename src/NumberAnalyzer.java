/**
 * NumberAnalyzer - holds one number and checks its properties.
 * Every property check is its own method, as the problem statement asks.
 *
 * Concepts shown here:
 *   - for loops and while loops
 *   - the modulus operator (%) to test divisibility and to pick out digits
 *   - boolean logic (&&, ||, !) and methods that return boolean
 */
public class NumberAnalyzer {

    // Largest number the program accepts (12 digits), so every result fits in a long.
    public static final long MAX_VALUE = 999_999_999_999L;

    private final long number;   // the number being analysed (encapsulated)

    public NumberAnalyzer(long number) {
        if (number < 0 || number > MAX_VALUE) {
            throw new IllegalArgumentException("Number must be between 0 and " + MAX_VALUE);
        }
        this.number = number;
    }

    public long getNumber() {
        return number;
    }

    /** Prime: greater than 1 and divisible only by 1 and itself. */
    public boolean isPrime() {
        if (number < 2) {
            return false;                     // 0 and 1 are not prime
        }
        if (number == 2) {
            return true;                      // 2 is the only even prime
        }
        if (number % 2 == 0) {
            return false;                     // other even numbers are not prime
        }
        // Only odd divisors up to the square root need to be tried.
        for (long i = 3; i * i <= number; i += 2) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    /** Composite: greater than 1 and not prime (0 and 1 are neither). */
    public boolean isComposite() {
        return number > 1 && !isPrime();
    }

    /** Sum of proper divisors (all factors except the number itself). */
    public long sumOfProperDivisors() {
        if (number <= 1) {
            return 0;
        }
        long sum = 1;                         // 1 divides every number > 1
        for (long i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                sum += i;
                long pair = number / i;       // factors come in pairs (i, n / i)
                if (pair != i) {
                    sum += pair;
                }
            }
        }
        return sum;
    }

    /** Perfect: equal to the sum of its proper divisors (e.g. 6 = 1 + 2 + 3). */
    public boolean isPerfect() {
        return number > 1 && sumOfProperDivisors() == number;
    }

    /** Armstrong: sum of each digit raised to the number of digits equals the number. */
    public boolean isArmstrong() {
        int digits = countDigits();
        long temp = number;
        long sum = 0;
        do {                                  // do-while so that 0 is also processed once
            long digit = temp % 10;           // last digit
            sum += power(digit, digits);
            temp /= 10;                       // drop the last digit
        } while (temp > 0);
        return sum == number;
    }

    /** Palindrome: reads the same forwards and backwards (e.g. 12321). */
    public boolean isPalindrome() {
        return reverse() == number;
    }

    /** Even: divisible by 2. */
    public boolean isEven() {
        return number % 2 == 0;
    }

    /** Returns every factor of the number in increasing order. */
    public long[] getFactors() {
        if (number == 0) {
            return new long[0];               // 0 has infinitely many factors - handled by the caller
        }
        // First pass: count how many factors there are, so the array has the exact size.
        int count = 0;
        for (long i = 1; i * i <= number; i++) {
            if (number % i == 0) {
                count += (i == number / i) ? 1 : 2;
            }
        }
        // Second pass: small factors fill the array from the front, their pairs from the back.
        long[] factors = new long[count];
        int front = 0;
        int back = count - 1;
        for (long i = 1; i * i <= number; i++) {
            if (number % i == 0) {
                factors[front++] = i;
                if (i != number / i) {
                    factors[back--] = number / i;
                }
            }
        }
        return factors;
    }

    /** Number of digits, counted with a while loop. */
    public int countDigits() {
        if (number == 0) {
            return 1;
        }
        int count = 0;
        long temp = number;
        while (temp > 0) {
            count++;
            temp /= 10;
        }
        return count;
    }

    /** Sum of the digits (e.g. 153 gives 1 + 5 + 3 = 9). */
    public long sumOfDigits() {
        long sum = 0;
        long temp = number;
        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }
        return sum;
    }

    /** The digits in reverse order (e.g. 123 gives 321). */
    public long reverse() {
        long reversed = 0;
        long temp = number;
        while (temp > 0) {
            reversed = reversed * 10 + temp % 10;
            temp /= 10;
        }
        return reversed;
    }

    /** base raised to exp using a loop (exact integer result, unlike Math.pow). */
    private static long power(long base, int exp) {
        long result = 1;
        for (int i = 0; i < exp; i++) {
            result *= base;
        }
        return result;
    }
}
