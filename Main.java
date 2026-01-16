import java.util.Scanner;

class CreditCard {
    public static boolean isValid(long number) {
        if (getSize(number) < 13 || getSize(number) > 16) {
            return false;
        }
        if (!(prefixMatched(number, 4) || prefixMatched(number, 5) || 
              prefixMatched(number, 37) || prefixMatched(number, 6))) {
            return false;
        }
        
        int sum = sumOfDoubleEvenPlace(number) + sumOfOddPlace(number);
        return sum % 10 == 0;
    }

    //I want to double every second digit
    public static int sumOfDoubleEvenPlace(long number) {
        int sum = 0;
        number = number / 10; // it will start every second digit from the right side
        while (number > 0) { // 
            int temp = (int)(number % 10);
            sum += getDigit(temp * 2);
            number /= 100; // it will skip one digit
        }
        return sum;
    }

    public static int getDigit(int number) {
        if (number < 10) {
            return number;
        } else {
            return (number % 10) + (number / 10);
        }
    }

    
    public static int sumOfOddPlace(long number) {
        int sum = 0;
        while (number > 0) {
            int temp = (int)(number % 10);
            sum += temp;
            number /= 100;
        }
        return sum;
    }

    public static boolean prefixMatched(long number, int d) {
        return getPrefix(number, getSize(d)) == d;
    }

    public static int getSize(long d) {
        int counter = 0;
        while (d > 0) { 
            d = d / 10;
            counter++;
        }
        return counter;
    }

    public static long getPrefix(long number, int k) {
        if (getSize(number) < k) {
            return number;
        }
        return (long)(number / Math.pow(10, getSize(number) - k));
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a credit card number as a long integer: ");
        long d = sc.nextLong();

        
        if (CreditCard.isValid(d)) {
            System.out.println(d + " is valid");
        } else {
            System.out.println(d + " is invalid");
        }
    }
}
