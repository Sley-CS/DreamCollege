

public class PersonalDetails {

    private final String firstName;
    private final String lastName;

    public PersonalDetails(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

/*     //_________TEST___________
    public static void main(String[] args) {
        PersonalDetails person = 
            new PersonalDetails("Anna", "Denise");
        System.out.println("First Name: " + person.getFirstName());
        System.out.println("Last Name: " + person.getLastName());
    } */
}