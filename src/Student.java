
import java.time.LocalDate;  // Import the LocalDateTime class

public class Student extends Person {
    
    /*_______________STUDENT ATTRIBUTES_____________________________________ */
    
    private String studentId;
    private String major;

    /*_______________STUDENT CONSTRUCTOR____________________________________ */

    public Student(
        String firstName, 
        String lastName, 
        LocalDate dateOfBirth, 
        ContactInfo contactInfo, 
        Account account,
        String studentId,
        String major) {

            super(
                firstName, 
                lastName, 
                dateOfBirth, 
                contactInfo, 
                account
            );
                this.studentId = studentId;
                this.major     = major;
    }

    /*_______________STUDENT GETTERS________________________________________ */

    // get student ID
    public String getStudentId() {
        return studentId;
    }

    // get major
    public String getMajor() {
        return major;
    }

    /*_______________STUDENT SETTERS________________________________________ */
    
    // set student ID
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    // set major
    public void setMajor(String major) {
        this.major = major;
    }
}
