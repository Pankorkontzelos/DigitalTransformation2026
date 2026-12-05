package gr.aueb.dt.ch5;

import java.util.Scanner;

/**
 * Defines two methods, isEven and isOdd,
 * that check if an int is even or odd.
 */
public class EvenOddApp {

    public static void main(String[] args) {
        int num = 0;

        num = getInt();
        printResult(num);
    }

    /**
     * Reads an int from the standard input.
     *
     * @return  the int the user typed.
     */
    public static int getInt() {
        Scanner in = new Scanner(System.in);

        System.out.print("Please insert an int: ");
        return in.nextInt();
    }

    /**
     * Prints whether an int is even or odd.
     *
     * @param num   the input int.
     */
    public static void printResult(int num) {
        if (isEven(num)) {
            System.out.printf("%d is even\n", num);
        } else {
            System.out.printf("%d is odd\n", num);
        }
    }

    /**
     * Checks if an int is even.
     *
     * @param num   the input int.
     * @return      true if num is even, false otherwise.
     */
    public static boolean isEven(int num) {
        return num % 2 == 0;
    }

    /**
     * Checks if an int is odd.
     *
     * @param num   the input int.
     * @return      true if num is odd, false otherwise.
     */
    public static boolean isOdd(int num) {
        return !isEven(num);
    }
}