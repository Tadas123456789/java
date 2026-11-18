package methods2;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Task2 {
    public static long daysBetween(int year_from, int month_from, int day_from, int year_to, int month_to, int day_to) {
        LocalDate fromDate = LocalDate.of(year_from, month_from, day_from);
        LocalDate toDate = LocalDate.of(year_to, month_to, day_to);
        return Math.abs(ChronoUnit.DAYS.between(fromDate, toDate));
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter starting year: ");
        int year_from = scanner.nextInt();
        System.out.print("Enter starting month: ");
        int month_from = scanner.nextInt();
        System.out.print("Enter starting day: ");
        int day_from = scanner.nextInt();

        System.out.print("Enter ending year: ");
        int year_to = scanner.nextInt();
        System.out.print("Enter ending month: ");
        int month_to = scanner.nextInt();
        System.out.print("Enter ending day: ");
        int day_to = scanner.nextInt();

        long result = daysBetween(year_from, month_from, day_from, year_to, month_to, day_to);

        System.out.println("Number of days between the two dates: " + result);

        scanner.close();

    }
}
