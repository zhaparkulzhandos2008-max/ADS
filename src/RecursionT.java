import java.util.Scanner;

public class RecursionT {
    // Task 1
    static int sumOfSquares(int n) {
        if (n == 1) return 1;
        return n * n + sumOfSquares(n - 1);
    }

    // Task 2: Sum of first n elements of an array
    static int sumArray(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sumArray(arr, n - 1);
    }

    // Task 3
    static int sumN(int n) {
        if (n == 1) return 1;
        return n + sumN(n - 1);
    }

    // Task 4
    static long sumPowers(int b, int n) {
        if (n == 0) return 1;
        return (long) Math.pow(b, n) + sumPowers(b, n - 1);
    }

    // Task 5
    static void reverseIntegers(Scanner sc, int n, int total) {
        if (n == 0) return;
        int x = sc.nextInt();
        reverseIntegers(sc, n - 1, total);
        if(n==total){
            System.out.print(x);
        } else{
            System.out.print(" " + x);
        }
        if(n==1) System.out.println();
    }

    // Task 6
    static void reverseStrings(Scanner sc, int n) {
        if (n == 0) return;
        char[] s = sc.next().toCharArray();
        reverseStrings(sc, n - 1);
        System.out.println(new String(s));
    }

    }
