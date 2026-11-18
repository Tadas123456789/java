package methods3;
import java.util.Scanner;

public class Task3 {
    public static int sumgdigits(int x) {
        if (x < 10) {
            return x;
        } else {
            return x % 10 + sumgdigits(x / 10);
        }}      
          public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter a natural number: ");
            int number = scanner.nextInt();

            int result = sumgdigits(number);

            System.out.println("Sum of digits: " + result);

            scanner.close();
        
}
}
