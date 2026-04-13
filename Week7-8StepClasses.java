import java.util.Scanner;

class NumberChecker {

    public static int sumOfDivisors(int num) {
        int sum = 0;

        for (int i = 1; i <= num / 2; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }

        return sum;
    }

    // Perfect Number
    public static boolean isPerfect(int num) {
        return sumOfDivisors(num) == num;
    }

    // Abundant Number
    public static boolean isAbundant(int num) {
        return sumOfDivisors(num) > num;
    }

    // Deficient Number
    public static boolean isDeficient(int num) {
        return sumOfDivisors(num) < num;
    }

    // Factorial helper
    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    // Strong Number
    public static boolean isStrong(int num) {
        int original = num;
        int sum = 0;

        while (num > 0) {
            int digit = num % 10;
            sum += factorial(digit);
            num /= 10;
        }

        return sum == original;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        
        if (NumberChecker.isPerfect(num)) {
            System.out.println(num + " is a Perfect Number");
        } else {
            System.out.println(num + " is NOT a Perfect Number");
        }

        if (NumberChecker.isAbundant(num)) {
            System.out.println(num + " is an Abundant Number");
        } else {
            System.out.println(num + " is NOT an Abundant Number");
        }

        if (NumberChecker.isDeficient(num)) {
            System.out.println(num + " is a Deficient Number");
        } else {
            System.out.println(num + " is NOT a Deficient Number");
        }

        if (NumberChecker.isStrong(num)) {
            System.out.println(num + " is a Strong Number");
        } else {
            System.out.println(num + " is NOT a Strong Number");
        }

        sc.close();
    }
}