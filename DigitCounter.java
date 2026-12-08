import java.util.Scanner;

public class DigitCounter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        long number;
        int digits = 0;

        System.out.print("Enter an integer: ");
        number = input.nextLong();

        number = Math.abs(number);

        if (number == 0) {
            digits = 1;
        }
        else {
            do {
                digits++;
                number = number / 10;
            } while (number != 0);
        }

        System.out.println("Number of digits = " + digits);

        input.close();
    }
}
