
import java.util.Random;

/**
 * RainfallMonitor
 * ----------------
 * NARO Namulonge maize demo farm - daily rainfall monitor.
 *
 * (i)   Generates 30 random daily rainfall readings (0-60 mm).
 * (ii)  Computes and displays total and average monthly rainfall.
 * (iii) Counts "wet days" (rainfall > 30 mm).
 * (iv)  Classifies the month as Dry / Normal / Flood-risk.
 */
public class RainfallMonitor {

    private static final int DAYS_IN_MONTH = 30;
    private static final double MAX_DAILY_RAINFALL = 60.0;
    private static final double WET_DAY_THRESHOLD = 30.0;

    public static void main(String[] args) {

        // (i) Generate 30 random daily readings between 0 and 60 mm
        double[] dailyRainfall = new double[DAYS_IN_MONTH];
        Random random = new Random();

        for (int day = 0; day < DAYS_IN_MONTH; day++) {
            dailyRainfall[day] = random.nextDouble() * MAX_DAILY_RAINFALL;
        }

        // Print the readings
        System.out.println("Daily rainfall readings (mm):");
        for (int day = 0; day < DAYS_IN_MONTH; day++) {
            System.out.printf("Day %2d: %6.2f mm%n", day + 1, dailyRainfall[day]);
        }

        // (ii) Total and average
        double total = 0.0;
        for (double reading : dailyRainfall) {
            total += reading;
        }
        double average = total / DAYS_IN_MONTH;

        // (iii) Wet days count
        int wetDays = 0;
        for (double reading : dailyRainfall) {
            if (reading > WET_DAY_THRESHOLD) {
                wetDays++;
            }
        }

        // (iv) Classification
        String classification;
        if (total <= 300) {
            classification = "Dry";
        } else if (total < 600) {
            classification = "Normal";
        } else {
            classification = "Flood-risk";
        }

        System.out.println();
        System.out.printf("Total monthly rainfall: %.2f mm%n", total);
        System.out.printf("Average daily rainfall: %.2f mm%n", average);
        System.out.println("Wet days (> 30 mm): " + wetDays);
        System.out.println("Month classification: " + classification);
    }
}
