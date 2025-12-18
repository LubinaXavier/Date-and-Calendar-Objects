import java.util.Date;
import java.util.TimeZone;

public class DateMethodsDemo {
    public static void main(String[] args) {
      TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));

        
        // 1. Create Date object with current date & time
        Date now = new Date();
        System.out.println("1. Current Date & Time: " + now);

       
        // 2. Get time in milliseconds
        System.out.println("3. Milliseconds since Jan 1, 1970: " + now.getTime());

        
        // 3. Create Date object using milliseconds
        long millis = now.getTime();    // milliseconds since Jan 1, 1970
        Date dateFromMillis = new Date(millis);
        System.out.println("2. Date from Milliseconds: " + dateFromMillis);


        // 4. Set time using milliseconds
        Date newDate = new Date();
        newDate.setTime(millis + 2 * 24 * 60 * 60 * 1000); // add 2 days
        System.out.println("4. Date after 2 days: " + newDate);

        
        // 5. Compare dates
        Date pastDate = new Date(millis - 2 * 24 * 60 * 60 * 1000); // 2 days before
        System.out.println("5. Is pastDate before now? " + pastDate.before(now));  //true
        System.out.println("5. Is newDate after now? " + newDate.after(now));      //true

        
        // 6. Compare using compareTo
        System.out.println("6. Compare pastDate and now: " + pastDate.compareTo(now)); // negative
        System.out.println("6. Compare now and pastDate: " + now.compareTo(pastDate));  // positive
        System.out.println("6. Compare now and now: " + now.compareTo(now));           // 0

        
        // 7. Clone a Date object
        Date clonedDate = (Date) now.clone();
        System.out.println("7. Cloned Date: " + clonedDate);

        
        // 8. Convert to readable string
        System.out.println("8. Readable Date String: " + now.toString());
    }
}
