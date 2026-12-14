
import java.time.LocalDate;  // Import the LocalDateTime class

public class Person {

    /*_______________PERSON ATTRIBUTES_____________________________________ */
    
    private String firstName;
    private String lastName;

    private LocalDate dateOfBirth;

    private ContactInfo contactInfo;
    private Account account;

    /*_______________PERSON CONSTRUCTOR____________________________________ */

    public Person(
        String firstName, 
        String lastName, 
        LocalDate dateOfBirth, 
        ContactInfo ContactInfo, 
        Account account) {

            this.firstName   = firstName;
            this.lastName    = lastName;
            this.dateOfBirth = dateOfBirth;
            this.contactInfo = ContactInfo;
            this.account     = account;
    }

    /*_______________PERSON GETTER METHODS__________________________________*/
    
    // get person's full name
    public String getFullName() {
        return firstName + " " + lastName;
    }

    // get person's date of birth
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    // get person's contact information
    public ContactInfo getContactInfo() {
        return contactInfo;
    }

    // get person's account
    public Account getAccount() {
        return account;
    }

    // get person's first name
    public String getFirstName() {
        return firstName;
    }

    // get person's last name
    public String getLastName() {
        return lastName;
    }

    /*_______________PERSON SETTER METHODS__________________________________*/

    // set person's first name
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // set person's last name
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // set person's contact information
    public void addContactInfo(
        ContactInfo contactInfo) {
            this.contactInfo = contactInfo;
    }

    // set person's account
    public void addAccount(Account account) {
        this.account = account;
    }

    //===================================================================

    /*____PERSON TEST_________________________ */
    /*
    public static void main(String[] args) {
        // Create a new person
        Person person = new Person(
            "John", 
            "Doe", 
            LocalDateTime.now(), 
            null, 
            null);

        // Print person's full name
        System.out.println("Full Name: " + person.getFullName());
        // Print person's date of birth
        System.out.println("Date of Birth: " + person.getDateOfBirth());
        // Print person's contact information
        System.out.println("Contact Info: " + person.getContactInfo());
        // Print person's account
        System.out.println("Account: " + person.getAccount());

    }
    */
}