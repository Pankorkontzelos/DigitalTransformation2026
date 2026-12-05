package gr.aueb.dt.ch5;

import java.util.Scanner;

/**
 * Calculate the power of an int with
 * a method that returns the base raised
 * into a power, base^power.
 *
 * In the main method the user inserts two ints,
 * the base and the power, then the power method
 * is invoked and then the user gets feedback.
 */
public class PowerApp {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 0;

        System.out.println("Παρακαλώ εισάγετε τη βάση (base) και τη δύναμη (power):");
        base = in.nextInt();
        power = in.nextInt();

        result = pow(base, power);

        System.out.printf("%d ^ %d = %d\n", base, power, result);


    }

    public static int pow(int base, int power) {
        int result = 1;
        for (int i = 1; i <= power; i++) {
            result *= base;
        }
        return result;
    }
}