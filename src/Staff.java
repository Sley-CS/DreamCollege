
import java.time.LocalDate;  // Import the LocalDateTime class


public class Staff extends Person {
    
    /*_______________STAFF ATTRIBUTES_____________________________________ */
    
    private String staffId;
    private String role;

    /*_______________STAFF CONSTRUCTOR____________________________________ */

    public Staff(
        String firstName, 
        String lastName, 
        LocalDate dateOfBirth, 
        ContactInfo contactInfo, 
        Account account,
        String staffId,
        String role) {

            super(firstName, lastName, dateOfBirth, contactInfo, account);
                this.staffId = staffId;
                this.role = role;
    }

    /*_______________STAFF GETTERS________________________________________ */

    // get staff ID
    public String getStaffId() {
        return staffId;
    }

    // get role
    public String getRole() {
        return role;
    }

    /*_______________STAFF SETTERS________________________________________ */
    
    // set staff ID
    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    // set role
    public void setRole(String role) {
        this.role = role;
    }

    /*______TEST METHODS_________________________________________________ */
    /*
    public static void main(String[] args) {
        // Create a new staff member
        Staff staff = new Staff(

            "John", 
            "Doe",

            LocalDate.of(1980, 1, 1),

            new ContactInfo(
                "john.doe@example.com", "555-1234", 
                "123 Main St"),

            new Account(
                "johndoe", 
                "password123", 
                AccountType.STAFF),

            "S001",
            "Advisor"
        );

        // Print staff member's full name and role
        System.out.println("Staff Member: " + staff.getFullName());
        System.out.println("Role: " + staff.getRole());
        System.out.println("Staff ID: " + staff.getStaffId());
        System.out.println("Contact Info: " + staff.getContactInfo());
        System.out.println("Account: " + staff.getAccount());
        System.out.println("Date Created: " + staff.getAccount().getDateCreated());
        System.out.println("Account Status: " + staff.getAccount().getStatus());
    }
    */
}
