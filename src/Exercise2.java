import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Exercise2 {
    public static void main(String[] args) {
        // Test BookingValidator
        System.out.println("=== Testing BookingValidator ===");
        LocalDateTime futureTime = LocalDateTime.now().plusDays(2);
        System.out.println("Future time valid? " +
                BookingValidator.isValidBookingTime(futureTime));
        System.out.println("3 hours valid? " +
                BookingValidator.isValidDuration(3));
        System.out.println("5 hours valid? " +
                BookingValidator.isValidDuration(5));

        // Test FeeCalculator
        System.out.println("\n=== Testing FeeCalculator ===");
        System.out.println("Standard 2h: LKR " +
                FeeCalculator.calculateTotal("STANDARD", 2));
        System.out.println("Urgent 3h: LKR " +
                FeeCalculator.calculateTotal("URGENT", 3));

        // Test DateTimeFormatter
        System.out.println("\n=== Testing DateTimeFormatter ===");
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Standard: " +
                DateTimeFormatterUtil.formatDateTime(now));
        System.out.println("Long: " +
                DateTimeFormatterUtil.formatDateLong(now));
        System.out.println("Time: " +
                DateTimeFormatterUtil.formatTime(now));
    }
}




class BookingValidator {
    private BookingValidator() {}

    public static boolean isValidBookingTime(LocalDateTime bookingTime) {
        return bookingTime.isAfter(LocalDateTime.now());
    }

    public static boolean isValidDuration(int hours) {
        return hours >= 1 && hours <= 4;
    }

    public static boolean isSlotAvailable(
            LocalDateTime newStart,
            LocalDateTime newEnd,
            LocalDateTime existingStart,
            LocalDateTime existingEnd) {
        return newStart.isAfter(existingEnd) || newEnd.isBefore(existingStart);
    }
}




class FeeCalculator {
    private FeeCalculator() {}

    private static final double STANDARD_RATE = 1500.0;
    private static final double URGENT_RATE = 2500.0;
    private static final double GROUP_RATE = 1200.0;
    private static final double PLATFORM_FEE_PERCENTAGE = 0.15;

    // Existing method
    public static double calculateBaseFee(String bookingType, int hours) {
        double rate;

        if (bookingType.equalsIgnoreCase("STANDARD")) {
            rate = STANDARD_RATE;
        } else if (bookingType.equalsIgnoreCase("URGENT")) {
            rate = URGENT_RATE;
        } else if (bookingType.equalsIgnoreCase("GROUP")) {
            rate = GROUP_RATE;
        } else {
            throw new IllegalArgumentException("Invalid booking type");
        }

        return rate * hours;
    }

    public static double calculatePlatformFee(double baseFee) {
        return baseFee * PLATFORM_FEE_PERCENTAGE;
    }

    // Existing method
    public static double calculateTotal(String bookingType, int hours) {
        double base = calculateBaseFee(bookingType, hours);
        double platform = calculatePlatformFee(base);
        return base + platform;
    }

    // ✅ New method to support SessionRequest directly
    public static double calculateTotal(SessionRequest session) {
        int hours = 1; // default duration, adjust if SessionRequest has duration
        String type;

        if (session.getMaxStudents() > 1) {
            type = "GROUP";
        } else if (session.isUrgent()) {
            type = "URGENT";
        } else {
            type = "STANDARD";
        }

        return calculateTotal(type, hours);
    }
}




class DateTimeFormatterUtil { // renamed
    private DateTimeFormatterUtil() {
    }

    public static String formatDateTime(LocalDateTime dateTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return dateTime.format(formatter);
    }

    public static String formatDateLong(LocalDateTime dateTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM dd, yyyy");
        return dateTime.format(formatter);
    }

    public static String formatTime(LocalDateTime dateTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("h:mm a");
        return dateTime.format(formatter);
    }
}

