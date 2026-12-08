//Write a program to replace all zeros in a number n with the digit 5
import java.util.Scanner;
public class zerotofive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int result = 0;
        if (n==0) {
            result = 5;

        } else {
            while (n > 0) {
                int digit = n % 10;
            }
        }
    }
}