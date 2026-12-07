# Number Property Explorer

**OOP with Java (1BCS302) — Micro-Project, Statement No. 4**
Difficulty: Moderate · Dept. of CSE, B.L.D.E.A's V. P. Dr. P. G. Halakatti College of Engineering and Technology, Vijayapur

## Team

| Roll No. | Name | USN | GitHub username |
|---|---|---|---|
| 1 | Abdul Gani Abdul Azeez Badeghar | 2BL25CS001 | [AbdulGaniB](https://github.com/AbdulGaniB) |

## Problem statement (in our own words)

The user types in any whole number. The program examines that number and tells the user
every special property it has:

- whether it is **prime**, **composite**, or neither (0 and 1)
- whether it is a **perfect** number (equal to the sum of its proper divisors, e.g. 28 = 1 + 2 + 4 + 7 + 14)
- whether it is an **Armstrong** number (sum of each digit raised to the number of digits equals the number, e.g. 153 = 1³ + 5³ + 3³)
- whether it is a **palindrome** (reads the same backwards, e.g. 12321)
- the complete list of its **factors**

Each check is written as its own method, and the results are printed as a clean report with a
one-line summary. The program is menu-driven, keeps running until the user exits, and never
crashes on bad input.

**Objectives**

1. Write a separate method for each number property.
2. Use `while`/`for` loops and the modulus operator `%` to test divisibility and extract digits.
3. Combine conditions with boolean logic and return `true`/`false` results.
4. Validate input and present the results as a clear, readable summary.

## OOP concepts used and where they appear

| Concept | Where it appears |
|---|---|
| `for` loops | `NumberAnalyzer.isPrime()`, `sumOfProperDivisors()`, `getFactors()`, `power()`; `RangeExplorer.printMatches()`; `PropertyReport.printFactors()` |
| `while` loops | `NumberAnalyzer.countDigits()`, `sumOfDigits()`, `reverse()`; `Main.readLong()` (repeats until input is valid); `RangeExplorer.pad()` |
| `do-while` loop | `Main.main()` (menu repeats until 0); `NumberAnalyzer.isArmstrong()` |
| Modulus operator `%` | `NumberAnalyzer` — divisibility in `isPrime()`, `sumOfProperDivisors()`, `getFactors()`, `isEven()`; digit extraction (`n % 10`) in `isArmstrong()`, `reverse()`, `sumOfDigits()` |
| Boolean logic (`&&`, `\|\|`, `!`) and boolean methods | `isPrime()`, `isComposite()` (`n > 1 && !isPrime()`), `isPerfect()`, `isArmstrong()`, `isPalindrome()`, `isEven()`; `Main.isWholeNumber()` |
| Methods (one per check) | `NumberAnalyzer` — `isPrime`, `isComposite`, `isPerfect`, `isArmstrong`, `isPalindrome`, `getFactors` and helpers |
| Classes, objects, constructors | `NumberAnalyzer(long)`, `PropertyReport(NumberAnalyzer)`, `RangeExplorer(long, long)` |
| Encapsulation | `private final` fields in all three classes, read through methods such as `getNumber()` |
| `static` and `final` | `NumberAnalyzer.MAX_VALUE`, `RangeExplorer.MAX_RANGE_SIZE`, static helper `power()` |
| Arrays | `long[]` of factors in `getFactors()`; sample array in `Main.runDemo()` |
| `switch` | Menu in `Main.main()`; property choice in `RangeExplorer.printMatches()` |

## Project structure

```
oopj-microproject-01/
|-- README.md
|-- src/
|   |-- Main.java            menu, input validation, program entry point
|   |-- NumberAnalyzer.java  one method per property check
|   |-- PropertyReport.java  prints the report and summary
|   \-- RangeExplorer.java   finds special numbers in a range
|-- output/                  console output (.txt) and screenshots (.png)
|-- report/                  project report (PDF)
\-- .gitignore
```

## How to compile and run

Requires JDK 8 or later. From the repository folder:

```
javac -d out src/*.java
java -cp out Main
```

(Alternatively: `javac src/*.java` then `java -cp src Main`.)

## Sample input and expected output

**Menu option 1, input `28`**

```
==================================================
  PROPERTY REPORT FOR 28
==================================================
  Digits         : 2
  Sum of digits  : 10
  Reverse        : 82
  Even / Odd     : Even

  Prime          : NO
  Composite      : YES
  Perfect        : YES  (proper divisors add up to 28, equal)
  Armstrong      : NO  (2-digit check)
  Palindrome     : NO  (reverse is 82)

  Factor count   : 6
  Factors        : 1, 2, 4, 7, 14, 28

  SUMMARY: 28 is Composite, Perfect (2 of 5 properties).
==================================================
```

**Error case — input `abc`, then `-5`**

```
Enter a number (0 to 999999999999): abc
  Invalid input 'abc'. Please enter a whole number.
Enter a number (0 to 999999999999): -5
  Out of range. Enter a value between 0 and 999999999999.
```

More cases (153, 12321, 97, 0, 1, the largest 12-digit prime, range search and demo) are in the
`output/` folder.
