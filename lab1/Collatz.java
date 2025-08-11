/** Class that prints the Collatz sequence starting from a given number.
 *  @author YOUR NAME HERE
 */
public class Collatz {
    /** Returns the next number k in the Collatz sequence. */
    public static int nextNumber(int n) {
        return (n % 2 == 0) ? (n / 2) : (3 * n + 1);
    }

    public static void main(String[] args) {
        int n = 5;

        System.out.print(n + " ");

        while (n > 1) {
            n = nextNumber(n);
            System.out.print(n + " ");
        }
    }

    public static void collatz(int n) {
        System.out.print(n + " ");

        if (n == 1) {
            return;
        }

        // recursive case encompasses both block below!
        if (n % 2 == 0)
            collatz(n / 2);
        else
            collatz(3 * n + 1);
    }
}

