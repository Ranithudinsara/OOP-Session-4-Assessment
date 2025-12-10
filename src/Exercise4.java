import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

public class Exercise4 {
        public static void main(String[] args) {
            System.out.println("=== Testing SessionRequest Builder ===\n");

            // 1. Simple session (only required fields)
            SessionRequest simple = new SessionRequest.Builder(
                    "STU-001",
                    "MEN-001",
                    "Java Basics"
            ).build();
            System.out.println("1. Simple Session:");
            System.out.println(simple);
            System.out.println();

            // 2. Session with notes and materials
            SessionRequest detailed = new SessionRequest.Builder(
                    "STU-002",
                    "MEN-002",
                    "Spring Boot"
            )
                    .sessionNotes("Focus on exception handling")
                    .materialsNeeded(List.of("Laptop", "Spring Boot docs", "Postman"))
                    .preferredTime(LocalDateTime.now().plusDays(3))
                    .build();
            System.out.println("2. Detailed Session:");
            System.out.println(detailed);
            System.out.println();

            // 3. Urgent session
            SessionRequest urgent = new SessionRequest.Builder(
                    "STU-003",
                    "MEN-003",
                    "Database Design"
            )
                    .isUrgent(true)
                    .preferredTime(LocalDateTime.now().plusDays(2))
                    .sessionNotes("Need help before exam!")
                    .build();
            System.out.println("3. Urgent Session:");
            System.out.println(urgent);
            System.out.println();

            // 4. Group session
            SessionRequest group = new SessionRequest.Builder(
                    "STU-004",
                    "MEN-004",
                    "React Fundamentals"
            )
                    .maxStudents(4)
                    .materialsNeeded(List.of("Laptop", "VS Code", "Node.js installed"))
                    .build();
            System.out.println("4. Group Session:");
            System.out.println(group);
            System.out.println();

            // 5. Validation test - should throw an error
            try {
                SessionRequest invalid = new SessionRequest.Builder(
                        "STU-005",
                        "MEN-005",
                        "Advanced Java"
                )
                        .maxStudents(1) // Invalid group session
                        .build();
            } catch (IllegalArgumentException e) {
                System.out.println("5. Validation Test:");
                System.out.println("Caught error: " + e.getMessage());
            }
        }

}

class SessionRequest {
    // Required fields
    private final String studentId;
    private final String mentorId;
    private final String subject;

    // Optional fields
    private final String sessionNotes;
    private final List<String> materialsNeeded;
    private final boolean isUrgent;
    private final LocalDateTime preferredTime;
    private final int maxStudents;

    // Private constructor
    private SessionRequest(Builder builder) {
        this.studentId = builder.studentId;
        this.mentorId = builder.mentorId;
        this.subject = builder.subject;
        this.sessionNotes = builder.sessionNotes;
        this.materialsNeeded = new ArrayList<>(builder.materialsNeeded); // defensive copy
        this.isUrgent = builder.isUrgent;
        this.preferredTime = builder.preferredTime;
        this.maxStudents = builder.maxStudents;
    }

    // Getters
    public String getStudentId() { return studentId; }
    public String getMentorId() { return mentorId; }
    public String getSubject() { return subject; }
    public String getSessionNotes() { return sessionNotes; }
    public List<String> getMaterialsNeeded() { return new ArrayList<>(materialsNeeded); }
    public boolean isUrgent() { return isUrgent; }
    public LocalDateTime getPreferredTime() { return preferredTime; }
    public int getMaxStudents() { return maxStudents; }

    @Override
    public String toString() {
        return "SessionRequest {\n" +
                "  Student: " + studentId + " | Mentor: " + mentorId + "\n" +
                "  Subject: " + subject + "\n" +
                "  Type: " + (maxStudents > 1 ? "Group (" + maxStudents + " students)" : "Individual") +
                " | Urgent: " + (isUrgent ? "Yes" : "No") + "\n" +
                "  Notes: " + (sessionNotes.isEmpty() ? "(none)" : sessionNotes) + "\n" +
                "  Materials: " + (materialsNeeded.isEmpty() ? "(none)" : materialsNeeded) + "\n" +
                "  Preferred Time: " + (preferredTime == null ? "Not specified" : preferredTime) + "\n" +
                "}";
    }

    // Static nested Builder class
    public static class Builder {
        // Required fields
        private final String studentId;
        private final String mentorId;
        private final String subject;

        // Optional fields with defaults
        private String sessionNotes = "";
        private List<String> materialsNeeded = new ArrayList<>();
        private boolean isUrgent = false;
        private LocalDateTime preferredTime = null;
        private int maxStudents = 1;

        // Constructor for required fields
        public Builder(String studentId, String mentorId, String subject) {
            if (subject == null || subject.isEmpty()) {
                throw new IllegalArgumentException("Subject cannot be empty");
            }
            this.studentId = studentId;
            this.mentorId = mentorId;
            this.subject = subject;
        }

        // Fluent setters for optional fields
        public Builder sessionNotes(String notes) {
            this.sessionNotes = notes;
            return this;
        }

        public Builder materialsNeeded(List<String> materials) {
            this.materialsNeeded = new ArrayList<>(materials);
            return this;
        }

        public Builder isUrgent(boolean urgent) {
            this.isUrgent = urgent;
            return this;
        }

        public Builder preferredTime(LocalDateTime time) {
            this.preferredTime = time;
            return this;
        }

        public Builder maxStudents(int max) {
            this.maxStudents = max;
            return this;
        }

        // Build method with validation
        public SessionRequest build() {
            if (maxStudents > 1 && maxStudents < 2) {
                throw new IllegalArgumentException("Group sessions must allow at least 2 students");
            }
            if (isUrgent && preferredTime != null &&
                    preferredTime.isAfter(LocalDateTime.now().plusDays(7))) {
                throw new IllegalArgumentException("Urgent sessions cannot be scheduled more than 7 days in advance");
            }
            return new SessionRequest(this);
        }
    }
}