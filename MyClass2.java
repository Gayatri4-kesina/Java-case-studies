import java.util.Scanner;

class NumberProps {

    boolean isPositive(int n) { return n > 0; }
    boolean isNegative(int n) { return n < 0; }
    boolean isEven(int n)     { return n % 2 == 0; }
    boolean isOdd(int n)      { return n % 2 != 0; }

    // Perfect Number Check (recursive sum of divisors)
    int perfectSum(int n, int i) {
        if (i == n) return 0;
        return (n % i == 0 ? i : 0) + perfectSum(n, i + 1);
    }
    boolean isPerfect(int n) {
        if (n <= 1) return false;
        return perfectSum(n, 1) == n;
    }

    // Strong Number Check (sum of factorials of digits)
    int fact(int n) {
        if (n <= 1) return 1;
        return n * fact(n - 1);
    }
    int digitStrongSum(int n) {
        if (n == 0) return 0;
        return fact(n % 10) + digitStrongSum(n / 10);
    }
    boolean isStrong(int n) {
        if (n < 0) return false;
        return digitStrongSum(n) == n;
    }

    // Armstrong Check
    int power(int base, int exp) {
        if (exp == 0) return 1;
        return base * power(base, exp - 1);
    }
    int digits(int n) {
        if (n == 0) return 0;
        return 1 + digits(n / 10);
    }
    int armstrongSum(int n, int pow) {
        if (n == 0) return 0;
        return power(n % 10, pow) + armstrongSum(n / 10, pow);
    }
    boolean isArmstrong(int n) {
        if (n < 0) return false;
        int d = (n == 0) ? 1 : digits(n);
        return armstrongSum(n, d) == n;
    }

    // Prime Check
    boolean isPrimeRec(int n, int i) {
        if (i * i > n) return true;
        if (n % i == 0) return false;
        return isPrimeRec(n, i + 1);
    }
    boolean isPrime(int n) {
        if (n <= 1) return false;
        return isPrimeRec(n, 2);
    }

    // Palindrome Check
    int reverse(int n, int rev) {
        if (n == 0) return rev;
        return reverse(n / 10, rev * 10 + (n % 10));
    }
    boolean isPalindrome(int n) {
        if (n < 0) return false;
        return reverse(n, 0) == n;
    }

    // ----- Recursive Counter -----

    void countAll(int[] arr, int idx, int[] count) {

        if (idx == arr.length) return;

        int n = arr[idx];

        if (isPositive(n))  count[0]++;
        if (isNegative(n))  count[1]++;
        if (isEven(n))      count[2]++;
        if (isOdd(n))       count[3]++;
        if (isPerfect(n))   count[4]++;
        if (isStrong(n))    count[5]++;
        if (isArmstrong(n)) count[6]++;
        if (isPrime(n))     count[7]++;
        if (isPalindrome(n))count[8]++;

        countAll(arr, idx + 1, count);
    }
}

public class MyClass2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n (>=10): ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " integers:");
        int[] arr = new int[n];

        // Read numbers without using loops → recursion
        readInput(arr, sc, 0);

        NumberProps obj = new NumberProps();
        int[] count = new int[9];

        obj.countAll(arr, 0, count);

        System.out.println("Positive : " + count[0]);
        System.out.println("Negative : " + count[1]);
        System.out.println("Even     : " + count[2]);
        System.out.println("Odd      : " + count[3]);
        System.out.println("Perfect  : " + count[4]);
        System.out.println("Strong   : " + count[5]);
        System.out.println("Armstrong: " + count[6]);
        System.out.println("Prime    : " + count[7]);
        System.out.println("Palindrome:" + count[8]);
    }

    // Recursive input without loops
    static void readInput(int[] arr, Scanner sc, int index) {
        if (index == arr.length) return;
        arr[index] = sc.nextInt();
        readInput(arr, sc, index + 1);
    }
}
