public class ContactInfo {
    
    /*__________CONTACT INFORMATIONS______________________ */

    private String email  ;
    private String phone  ;
    private String address;

    /*__________CONTACT INFORMATIONS CONSTRUCTOR__________ */

    public ContactInfo(String email, String phone, String address) {
        this.email   = email;
        this.phone   = phone;
        this.address = address;
    }

    /*__________CONTACT INFORMATIONS GETTER METHODS__________ */

    // get email
    public String getEmail() {
        return email;
    }

    // get phone
    public String getPhone() {
        return phone;
    }

    // get address
    public String getAddress() {
        return address;
    }

    // get contact information as a string
    public String getContactInfo() {
        return "Email: " + email + "\n" +
               "Phone: " + phone + "\n" +
               "Address: " + address;
    }

    /*__________CONTACT INFORMATIONS SETTER METHODS__________ */

    // set email
    public void setEmail(String email) {
        this.email = email;
    }

    // set phone
    public void setPhone(String phone) {
        this.phone = phone;
    }

    // set address
    public void setAddress(String address) {
        this.address = address;
    }

    //===========================================================

    //_______Test Class_______
    /* 
    public static void main(String[] args) {
        contactInfo contact = new contactInfo(
            "person@email.com", "123-456-7890", 
            "123 Main St");
        System.out.println(contact.getContactInfo());
    }
    */
}
