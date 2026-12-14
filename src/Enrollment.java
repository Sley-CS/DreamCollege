

import java.time.LocalDate;

public class Enrollment {

    /*______ENROLLMENT ATTRIBUTES_______________________________________ */

    private final Student student;

    private final CourseSection section;
    private Grade grade;

    private EnrollmentStatus status;
    private final LocalDate enrollmentDate;

    /*______ENROLLMENT CONSTRUCTOR______________________________________ */
    
    public Enrollment(
        Student student,
        CourseSection section,
        LocalDate enrollmentDate) {

            this.student = student;
            this.section = section;
            this.grade = null;

            this.status = EnrollmentStatus.ENROLLED;
            this.enrollmentDate = enrollmentDate;
    }

    /*______ENROLLMENT GETTERS__________________________________________ */
    
    // get student
    public Student getStudent() {
        return student;
    }

    // get section
    public CourseSection getSection() {
        return section;
    }

    // get grade
    public Grade getGrade() {
        return grade;
    }

    // get status
    public EnrollmentStatus getStatus() {
        return status;
    }

    // get enrollment date
    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    /*______ENROLLMENT SETTERS__________________________________________ */

    // set grade
    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    // set status
    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }

     /*__________TO STRING __________________________________________*/

    @Override
    public String toString() {

        return """
                Student: %s
                Section: %s
                Enrollment Date: %s
                Status: %s
                Grade: %s
                """
                .formatted(
                        student.getFullName(),
                        section.sectionId(),
                        enrollmentDate,
                        status,
                        grade);
    }

    /*______TEST METHODS_________________________________________________ */
    /*
    public static void main(String[] args) {
       
        // Create a new student
        Student student = new Student(
            "John", "Doe",
            LocalDate.of(2000, 1, 1),
            new ContactInfo(
                "john.doe@example.com",
                "123-456-7890",
                "123 Main St"
            ),
            new Account(
                "johndoe",
                "password123",
                AccountType.STUDENT
            ),
            "S001",
            "Computer Science"
        );

        // create a course section
        CourseSection section = new CourseSection(
            "CS101-001",
            new Course(
                "Introduction to Programming",
                "CS101",
                3,
                new Department(
                    "Computer Science", 
                    "CS")
            ),
            new Semester("Fall", 2023),
            new Professor(
                "Jane", "Smith",
                LocalDate.of(1980, 5, 15),
                new ContactInfo(
                    "jane.smith@example.com",
                    "123-456-7890",
                    "123 Main St"
                )
            )
        );  
    }
    */
}
