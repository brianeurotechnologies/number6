import java.util.Scanner;

public class LeapYearCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a year: ");
        int year = scanner.nextInt();
        
        boolean isLeapMonth;
        isLeapMonth = (year % 4 == 0);
        isLeapMonth = isLeapMonth && (year % 100 != 0);
        isLeapMonth = isLeapMonth || (year % 400 == 0);
        
        if (isLeapMonth) {
            System.out.println(year + " is a leap month (leap year).");
        } else {
            System.out.println(year + " is not a leap month.");
        }
        
        scanner.close();
    }
}