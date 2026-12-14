
import java.time.LocalDate;  // Import the LocalDateTime class

public class Admin extends Person {
    
    /*_______________ADMIN ATTRIBUTES_____________________________________ */
    
    private String staffId;

    /*_______________ADMIN CONSTRUCTOR____________________________________ */

    public Admin(
        String firstName, 
        String lastName, 
        LocalDate dateOfBirth, 
        ContactInfo contactInfo, 
        Account account,
        String staffId) {

            super(
                firstName, 
                lastName, 
                dateOfBirth, 
                contactInfo, 
                account
            );
                this.staffId = staffId;
    }

    /*_______________ADMIN GETTERS________________________________________ */

    // get admin ID
    public String getAdminId() {
        return staffId;
    }

    /*_______________ADMIN SETTERS________________________________________ */
    
    // set admin ID
    public void setAdminId(String staffId) {
        this.staffId = staffId;
    }
}
