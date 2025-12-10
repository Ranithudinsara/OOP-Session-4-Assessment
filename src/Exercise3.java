import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Exercise3 {
    public static void main(String[] args) {

        List<Booking> bookings = new ArrayList<>();

        bookings.add(new Booking("STU-001", "MENT-001", "Math", LocalDateTime.of(2025, 12, 12, 10, 0), 2));
        bookings.add(new Booking("STU-002", "MENT-002", "Science", LocalDateTime.of(2025, 12, 13, 14, 0), 3));

        for (Booking b : bookings) {
            System.out.println("Booking ID: " + b.getBookingId());
            System.out.println("Student ID: " + b.getStudentId());
            System.out.println("Mentor ID: " + b.getMentorId());
            System.out.println("Subject: " + b.getSubject());
            System.out.println("Scheduled: " + b.getScheduledTime());
            System.out.println("Duration: " + b.getDurationHours() + "h");
            System.out.println("Created At: " + b.getCreatedAt());
            System.out.println("Status: " + b.getStatus());
            System.out.println("----------------------");
        }


    }
}

class Booking{
    final String bookingId;
    final String studentId;
    final String mentorId;
    final String subject;
    final LocalDateTime scheduledTime;
    final int durationHours;
    final LocalDateTime createdAt;
    final String status;

    static int bookingCounter;

    public Booking (String studentId, String mentorId, String subject, LocalDateTime scheduledTime, int durationHours){

        this.bookingId = String.format("BK-%03d", ++bookingCounter);
        this.studentId = studentId;
        this.mentorId = mentorId;
        this.subject = subject;
        this.scheduledTime = scheduledTime;
        this.durationHours = durationHours;
        this.createdAt = LocalDateTime.now();
        this.status = "PENDING";

    }

    public String getBookingId() {
        return bookingId; }

    public String getStudentId() {
        return studentId; }

    public String getMentorId() {
        return mentorId; }

    public String getSubject() {
        return subject; }

    public LocalDateTime getScheduledTime() {
        return scheduledTime; }

    public int getDurationHours() {
        return durationHours; }

    public LocalDateTime getCreatedAt() {
        return createdAt; }

    public String getStatus() {
        return status; }

}