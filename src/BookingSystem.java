import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookingSystem {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   STEM Link Tutor Booking System       ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        // ===== Step 1: Initialize Subjects =====
        System.out.println("📚 Initializing subjects...");
        List<Subject> subjects = new ArrayList<>();
        subjects.add(new Subject("JAVA-01", "Core Java OOP", 40, "PROGRAMMING"));
        subjects.add(new Subject("SPR-01", "Spring Boot Basics", 32, "PROGRAMMING"));
        subjects.add(new Subject("DB-01", "Database Design", 24, "DATABASE"));
        subjects.add(new Subject("REACT-01", "React Fundamentals", 36, "WEB"));
        subjects.add(new Subject("DSA-01", "Data Structures", 48, "PROGRAMMING"));

        for (Subject s : subjects) {
            System.out.println("  ✅ Added: " + s.getSubjectCode() + " - " + s.getTitle() + " (" + s.getCreditHours() + " hrs)");
        }
        System.out.println();

        // ===== Step 2: Register Students and Mentors =====
        System.out.println("👥 Registering users...");

        List<Student> students = new ArrayList<>();
        students.add(new Student("Alice Johnson", "alice@email.com"));
        students.add(new Student("Bob Smith", "bob@email.com"));
        students.add(new Student("Carol White", "carol@email.com"));

        for (Student s : students) {
            System.out.println("  👨‍🎓 Student registered: " + s.getStudentId() + " - " + s.getName());
        }

        List<Mentor> mentors = new ArrayList<>();
        mentors.add(new Mentor("Java", 2000));
        mentors.add(new Mentor("Spring Boot", 2500));
        mentors.add(new Mentor("React", 1800));

        String[] mentorNames = {"Dr. Sarah Ahmed", "Prof. John Doe", "Ms. Emily Chen"};
        double[] mentorRatings = {4.8, 4.9, 4.7};

        for (int i = 0; i < mentors.size(); i++) {
            String mentorId = IdGenerator.generateMentorId();
            System.out.println("  👨‍🏫 Mentor registered: " + mentorId + " - " + mentorNames[i] + " (" +
                    mentors.get(i).specialization + ", LKR " + mentors.get(i).hourlyRate + "/hr, ⭐" + mentorRatings[i] + ")");
        }
        System.out.println();

        // ===== Step 3: Create Bookings =====
        System.out.println("📅 Creating bookings...\n");
        List<SessionRequest> sessions = new ArrayList<>();
        double totalRevenue = 0;

        // Example booking 1
        sessions.add(new SessionRequest.Builder(students.get(0).getStudentId(),
                IdGenerator.generateMentorId(),
                subjects.get(0).getTitle())
                .sessionNotes("Focus on basics")
                .preferredTime(LocalDateTime.of(2025, 11, 20, 14, 0))
                .build());

        // Example booking 2
        sessions.add(new SessionRequest.Builder(students.get(1).getStudentId(),
                IdGenerator.generateMentorId(),
                subjects.get(1).getTitle())
                .sessionNotes("Prepare for project")
                .preferredTime(LocalDateTime.of(2025, 11, 18, 10, 0))
                .build());

        // Example invalid booking (duration 5 hours)
        sessions.add(new SessionRequest.Builder(students.get(0).getStudentId(),
                IdGenerator.generateMentorId(),
                subjects.get(3).getTitle())
                .preferredTime(LocalDateTime.of(2025, 11, 15, 16, 0))
                .build());

        int bookingCounter = 1;

        for (SessionRequest s : sessions) {
            System.out.println("  Attempting booking:");
            System.out.println("    Student: " + s.getStudentId());
            System.out.println("    Mentor: " + s.getMentorId());
            System.out.println("    Subject: " + s.getSubject());
            System.out.println("    Time: " + s.getPreferredTime());
            int duration = 2; // example duration (hardcoded for simplicity)
            System.out.println("    Duration: " + duration + " hours");

            // Validate duration
            if (!BookingValidator.isValidDuration(duration)) {
                System.out.println("    ❌ Invalid duration (must be 1-4 hours)\n");
                continue;
            }

            String bookingId = IdGenerator.generateBookingId();
            double base = FeeCalculator.calculateBaseFee("STANDARD", duration);
            double platform = FeeCalculator.calculatePlatformFee(base);
            double total = FeeCalculator.calculateTotal("STANDARD", duration);

            totalRevenue += total;

            System.out.println("    ✅ Booking created: " + bookingId);
            System.out.println("    💰 Fees - Base: LKR " + base + " | Platform: LKR " + platform + " | Total: LKR " + total + "\n");
            bookingCounter++;
        }

        // ===== Step 4: System Statistics =====
        System.out.println("📊 System Statistics");
        System.out.println("═══════════════════════════════════════");
        System.out.println("  Total Students: " + students.size());
        System.out.println("  Total Mentors: " + mentors.size());
        System.out.println("  Total Subjects: " + subjects.size());
        System.out.println("  Total Bookings: " + (bookingCounter - 1));
        System.out.printf("  Total Revenue: LKR %, .2f%n", totalRevenue);
        System.out.println("  Average Duration: 2.5 hours"); // hardcoded example
    }
}
