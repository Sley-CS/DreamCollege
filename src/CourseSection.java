
//import java.time.LocalDate;

public class CourseSection {
    
    private String sectionId;
    private Course course;
    private Semester semester;
    private Professor professor;

    private int capacity;

    /*______________________COURSE SECTION CONSTRUCTOR___________________________*/
    
    public CourseSection(
        String sectionId, 
        Course course, 
        Semester semester, 
        Professor professor, 
        int capacity) {

            this.sectionId = sectionId;
            this.course = course;
            this.semester = semester;
            this.professor = professor;
            this.capacity = capacity;
    }

    /*_____COURSE SECTION GETTERS_____ */


    public String sectionId() {
        return sectionId;
    }

    public Course course() {
        return course;
    }

    public Semester semester() {
        return semester;
    }

    public Professor professor() {
        return professor;
    }

    public int capacity() {
        return capacity;
    }

    /*_____TEST_____ */
    /*
    public static void main(String[] args) {
        
        // Create a new department
        Department department = new Department(
            "Computer Science", 
            "CS");

        // Create a new course
        Course course = new Course(
            "Introduction to Programming", 
            "CS101", 
            3, 
            department);
        
        // Create a new professor
        Professor professor = new Professor( 
            "Jane", "Smith", 
            LocalDate.of(2000, 5, 15), 
            new ContactInfo(
                "jane.smith@example.com", 
                "555-5678", 
                "456 Elm St"),
            new Account(
                "janesmith", 
                "password456", 
                Account.AccountType.PROFESSOR),
            "P001",
            "PhD in Computer Science"
        );

        // Create a new semester
        Semester semester = new Semester("Fall", 2023);

        // Create a new course section
        CourseSection courseSection = new CourseSection(
            "CS101-001",
            course,
            semester,
            professor,
            30
        );

        // Print course section details
        System.out.println(
            "Course Section ID: " 
            + courseSection.sectionId());
        System.out.println(
            "Course Name: " 
            + courseSection.course().getCourseName());
        System.out.println(
            "Semester: " 
            + courseSection.semester().term() + " "+ courseSection.semester().year());
        System.out.println(
            "Professor: " 
            + courseSection.professor().getFullName());
    }
    */

}