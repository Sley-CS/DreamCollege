
import java.time.LocalDate;  // Import the LocalDate class

public class Professor extends Person {
    
    /*_______________PROFESSOR ATTRIBUTES_____________________________________ */
    
    private String professorId;
    private String degree;

    /*_______________PROFESSOR CONSTRUCTOR____________________________________ */

    public Professor(
        String firstName, 
        String lastName, 
        LocalDate dateOfBirth, 
        ContactInfo contactInfo, 
        Account account,
        String professorId,
        String degree) {

            super(firstName, lastName, dateOfBirth, contactInfo, account);
                this.professorId = professorId;
                this.degree  = degree;
    }

    /*_______________PROFESSOR GETTERS________________________________________ */

    // get professor ID
    public String getProfessorId() {
        return professorId;
    }

    // get degree
    public String getDegree() {
        return degree;
    }

    /*_______________PROFESSOR SETTERS________________________________________ */
    
    // set professor ID
    public void setProfessorId(String professorId) {
        this.professorId = professorId;
    }

    // set degree
    public void setDegree(String degree) {
        this.degree = degree;
    }

}
