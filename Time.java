import java.util.Calendar;
import java.util.TimeZone;

public class TimeInCities {
    public static void main(String[] args) {
        showTime("San Francisco", -7);
        showTime("New York", -4);
        showTime("UTC", 0);
        showTime("London", 1);
        showTime("Dubai", 4);
        showTime("Bangalore", 5.5);
        showTime("Singapore", 8);
        showTime("Tokyo", 9);
        showTime("Sydney", 10);
        showTime("Wellington", 12);
    }

    public static void showTime(String city, double offset) {
        Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        int hours = cal.get(Calendar.HOUR_OF_DAY);
        int minutes = cal.get(Calendar.MINUTE);

        // Add offset
        hours += (int) offset;
        minutes += (int) ((offset - (int) offset) * 60);

        // Adjust for overflow
        if (minutes >= 60) {
            minutes -= 60;
            hours += 1;
        } else if (minutes < 0) {
            minutes += 60;
            hours -= 1;
        }

        if (hours >= 24) hours -= 24;
        if (hours < 0) hours += 24;

        System.out.printf("%-12s: %02d:%02d\n", city, hours, minutes);
    }
}
