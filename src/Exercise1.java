public class Exercise1 {
    public static void main(String[] args) {

        Student s1 = new Student("Alice Johnson", "alice@email.com");
        Student s2 = new Student("Bob Smith", "bob@email.com");
        Student s3 = new Student("Carol White", "carol@email.com");


        System.out.println(s1.getDetails());
        System.out.println(s2.getDetails());
        System.out.println(s3.getDetails());

        System.out.println("Total Students: " + Student.getTotalStudents());
    }
}

class Student {
    private final String studentId;
    private final String name;
    private final String email;
    private static int totalStudents = 0;

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
        this.studentId = IdGenerator.generateStudentId();
        totalStudents++;
    }

    public String getDetails() {
        return "Student Info:\nName: " + name + "\nStudentID: " + studentId + "\nEmail: " + email;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public static int getTotalStudents() {
        return totalStudents;
    }
}


