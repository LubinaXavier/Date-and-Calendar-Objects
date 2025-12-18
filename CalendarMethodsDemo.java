import java.util.Calendar;
import java.util.TimeZone;

public class CalendarMethodsDemo {
    public static void main(String[] args) {
      TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));

        // 1. Create a Calendar object with current date & time
        Calendar cal = Calendar.getInstance();
        System.out.println("1. Current Calendar Date & Time: " + cal.getTime());

        System.out.println(Calendar.YEAR);
        // 2. Get individual fields
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH) + 1; // Month starts from 0
        int day = cal.get(Calendar.DAY_OF_MONTH);
        int hour = cal.get(Calendar.HOUR_OF_DAY);
        int minute = cal.get(Calendar.MINUTE);
        int second = cal.get(Calendar.SECOND);
        System.out.println("2. Year: " + year + ", Month: " + month + ", Day: " + day);
        System.out.println("   Hour: " + hour + ", Minute: " + minute + ", Second: " + second);

        
       
        // 3. Set fields
        cal.set(Calendar.YEAR, 2024);
        cal.set(Calendar.MONTH, 11);   // December
        cal.set(Calendar.DAY_OF_MONTH, 25);
        System.out.println("3. After Setting Fields: " + cal.getTime());

        
        
        // 4. Add or subtract time
        cal.add(Calendar.DATE, 7); // add 7 days
        System.out.println("4. After Adding 7 Days: " + cal.getTime());

        cal.add(Calendar.MONTH, -2); // subtract 2 months
        System.out.println("4. After Subtracting 2 Months: " + cal.getTime());

        
        
        // 6. Get time in milliseconds
        System.out.println("6. Milliseconds since Jan 1, 1970: " + cal.getTimeInMillis());

        
        // 7. Clone Calendar object
        Calendar clonedCal = (Calendar) cal.clone();
        System.out.println("7. Cloned Calendar Date: " + clonedCal.getTime());

       
        // 8. Calendar constants (examples)
        System.out.println("8. Day of Week: " + cal.get(Calendar.DAY_OF_WEEK));
        System.out.println("8. Day of Week in Month: " + cal.get(Calendar.DAY_OF_WEEK_IN_MONTH));
        System.out.println("8. Day of Year: " + cal.get(Calendar.DAY_OF_YEAR));
        System.out.println("8. Week of Month: " + cal.get(Calendar.WEEK_OF_MONTH));
        System.out.println("8. Week of Year: " + cal.get(Calendar.WEEK_OF_YEAR));

        
    }
}
