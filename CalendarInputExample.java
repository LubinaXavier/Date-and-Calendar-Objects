import java.util.Calendar;
import java.util.Scanner;
import java.util.Date;
import java.util.InputMismatchException;

public class CalendarInputExample {
    public static void main(String[] args) {

        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter year: ");
            int year = sc.nextInt();

            System.out.print("Enter month (1-12): ");
            int month = sc.nextInt();

            System.out.print("Enter day: ");
            int day = sc.nextInt();

           
            Calendar cal = Calendar.getInstance();
            cal.set(year, month - 1, day); 
            System.out.println(cal.getTime());

        } 
        catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter numeric values only.");
        }
    }
}
