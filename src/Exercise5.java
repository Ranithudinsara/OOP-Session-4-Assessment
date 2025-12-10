import java.util.ArrayList;
import java.util.List;

public class Exercise5 {
    public static void main(String[] args) {

        // 1️⃣ Create mentors
        Mentor mentor1 = new Mentor("Java", 2000);
        Mentor mentor2 = new Mentor("Spring Boot", 2500);
        Mentor mentor3 = new Mentor("React", 1800);

        List<Mentor> mentors = new ArrayList<>();
        mentors.add(mentor1);
        mentors.add(mentor2);
        mentors.add(mentor3);

        System.out.println("👨‍🏫 Mentors:");
        for (Mentor m : mentors) {
            String mentorId = IdGenerator.generateMentorId();
            System.out.println("  " + mentorId + " | Specialization: " + m.specialization + " | Rate: " + m.hourlyRate + " | Rating: " + m.getRating());
        }

        // 2️⃣ Create subjects
        Subject subject1 = new Subject("JAVA-01", "Core Java", 40, "PROGRAMMING");
        Subject subject2 = new Subject("SPR-01", "Spring Boot", 32, "PROGRAMMING");
        Subject subject3 = new Subject("REACT-01", "React Basics", 36, "WEB");

        List<Subject> subjects = new ArrayList<>();
        subjects.add(subject1);
        subjects.add(subject2);
        subjects.add(subject3);

        System.out.println("\n📚 Subjects:");
        for (Subject s : subjects) {
            System.out.println("  " + s);
        }

        // 3️⃣ Generate student IDs
        String student1 = IdGenerator.generateStudentId();
        String student2 = IdGenerator.generateStudentId();
        String student3 = IdGenerator.generateStudentId();

        System.out.println("\n👨‍🎓 Students:");
        System.out.println("  " + student1);
        System.out.println("  " + student2);
        System.out.println("  " + student3);
    }
}

// ---- Mentor Class ----
class Mentor {
    final String specialization;
    final double hourlyRate;
    final double rating;

    public Mentor(String specialization, double hourlyRate) {
        this.specialization = specialization;
        this.hourlyRate = hourlyRate;
        this.rating = 5.0;
    }

    public double getRating() {
        return rating;
    }
}

// ---- Subject Class ----
final class Subject {
    private final String subjectCode;
    private final String title;
    private final int creditHours;
    private final String category;

    public Subject(String subjectCode, String title, int creditHours, String category) {
        this.subjectCode = subjectCode;
        this.title = title;
        this.creditHours = creditHours;
        this.category = category;
    }

    public String getSubjectCode() { return subjectCode; }
    public String getTitle() { return title; }
    public int getCreditHours() { return creditHours; }
    public String getCategory() { return category; }

    @Override
    public String toString() {
        return subjectCode + " - " + title + " (" + creditHours + " hrs) [" + category + "]";
    }
}

// ---- IdGenerator Class ----
class IdGenerator {
    private static int studentCounter = 1;
    private static int mentorCounter = 1;
    private static int bookingCounter = 1;

    private IdGenerator() {}

    public static String generateStudentId() {
        return String.format("STU-%03d", studentCounter++);
    }

    public static String generateMentorId() {
        return String.format("MEN-%03d", mentorCounter++);
    }

    public static String generateBookingId() {
        return String.format("BK-%03d", bookingCounter++);
    }
}

// ---- PlatformConstants Class ----
final class PlatformConstants {
    public static final int MIN_BOOKING_HOURS = 1;
    public static final int MAX_BOOKING_HOURS = 4;
    public static final int MAX_ADVANCE_BOOKING_DAYS = 30;

    public static final double STANDARD_HOURLY_RATE = 1500.0;
    public static final double URGENT_MULTIPLIER = 1.5;
    public static final double GROUP_DISCOUNT = 0.8;
    public static final double PLATFORM_FEE_PERCENTAGE = 0.15;

    public static final double MIN_MENTOR_RATING = 1.0;
    public static final double MAX_MENTOR_RATING = 5.0;
    public static final double MINIMUM_ACCEPTABLE_RATING = 3.0;

    private PlatformConstants() {
        throw new AssertionError("Cannot instantiate constants class");
    }
}
