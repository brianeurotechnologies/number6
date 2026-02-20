public class leapmonth {
    public static void main(String[] args) {
        // Declaration of the boolean variable
        boolean isLeapMonth;
        
        // Example year
        int year = 2024;
        isLeapMonth = (year % 4 == 0);
        isLeapMonth = isLeapMonth && (year % 100 != 0);
        isLeapMonth = isLeapMonth || (year % 400 == 0);
        
        System.out.println("Year " + year + " is a leap month? " + isLeapMonth);
    }
}