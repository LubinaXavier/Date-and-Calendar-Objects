import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Scanner;
import java.text.ParseException;

public class DateInputExample {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

        System.out.print("Enter a date (dd-MM-yyyy): ");
        String input = sc.nextLine();

        try {
            Date d = sdf.parse(input);   
            System.out.println("Parsed Date: " + d);
        } 
        catch (ParseException e) {
            System.out.println("Invalid date! Please enter in dd-MM-yyyy format.");
        }
    }
}
