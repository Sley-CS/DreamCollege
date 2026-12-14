

public class Course {
    
    private String courseName;
    private String courseCode;
    private int credits;
    private Department department;

    /*______________________COURSE CONSTRUCTOR___________________________*/
    
    public Course(
        String courseName, 
        String courseCode, 
        int credits, 
        Department department) {

            this.courseName = courseName;
            this.courseCode = courseCode;
            this.credits = credits;
            this.department = department;
    }

    /*______________________COURSE GETTERS_______________________________*/
    public String getCourseName() {
        return courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public int getCredits() {
        return credits;
    }

    public Department getDepartment() {
        return department;
    }

    /* TEST */
    /*
    public static void main(String[] args) {
        
        // Create a new department
        Department department = new Department(
            "Computer Science", "CS");

        // Create a new course
        Course course = new Course(
            "Introduction to Programming", 
            "CS101", 
            3, 
            department);

        // Print course details
        System.out.println("Course Name: " + course.getCourseName());
        System.out.println("Course Code: " + course.getCourseCode());
        System.out.println("Credits: " + course.getCredits());
        System.out.println(
            "Department: " + course.getDepartment().getDepartmentName());
    }
    */
}
