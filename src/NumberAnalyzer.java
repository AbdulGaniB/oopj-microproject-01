public class NumberAnalyzer {
    public static final long MAX_VALUE = 999_999_999_999L;

    private final long number;

    public NumberAnalyzer(long number) {
        if (number < 0 || number > MAX_VALUE) {
            throw new IllegalArgumentException("Number must be between 0 and " + MAX_VALUE);
        }
        this.number = number;
    }

    public long getNumber() {
        return number;
    }

    public boolean isPrime() {
        if (number < 2) {
            return false;
        }
        if (number == 2) {
            return true;
        }
        if (number % 2 == 0) {
            return false;
        }

        for (long i = 3; i * i <= number; i += 2) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public boolean isComposite() {
        return number > 1 && !isPrime();
    }

    public long sumOfProperDivisors() {
        if (number <= 1) {
            return 0;
        }
        long sum = 1;
        for (long i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                sum += i;
                long pair = number / i;
                if (pair != i) {
                    sum += pair;
                }
            }
        }
        return sum;
    }

    public boolean isPerfect() {
        return number > 1 && sumOfProperDivisors() == number;
    }

    public boolean isArmstrong() {
        int digits = countDigits();
        long temp = number;
        long sum = 0;
        do {
            long digit = temp % 10;
            sum += power(digit, digits);
            temp /= 10;
        } while (temp > 0);
        return sum == number;
    }

    public boolean isPalindrome() {
        return reverse() == number;
    }

    public boolean isEven() {
        return number % 2 == 0;
    }

    public long[] getFactors() {
        if (number == 0) {
            return new long[0];
        }

        int count = 0;
        for (long i = 1; i * i <= number; i++) {
            if (number % i == 0) {
                count += (i == number / i) ? 1 : 2;
            }
        }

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

    public long sumOfDigits() {
        long sum = 0;
        long temp = number;
        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }
        return sum;
    }

    public long reverse() {
        long reversed = 0;
        long temp = number;
        while (temp > 0) {
            reversed = reversed * 10 + temp % 10;
            temp /= 10;
        }
        return reversed;
    }

    private static long power(long base, int exp) {
        long result = 1;
        for (int i = 0; i < exp; i++) {
            result *= base;
        }
        return result;
    }
}
