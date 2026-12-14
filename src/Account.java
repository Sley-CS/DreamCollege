

import java.time.LocalDateTime;  // Import the LocalDateTime class

public class Account {

    /*______________________ACCOUNT ATTRIBUTES_______________________________*/

    private String userName;
    private String password;

    private LocalDateTime dateCreated;
    
    private AccountStatus status;       // ACTIVE, LOCKED, SUSPENDED
    private AccountType accountType; // admin, student, profesor, staff.

    /*______________________ACCOUNT CONSTRUCTORS______________________________*/

    // for creating new accounts
    public Account(
        String userName, 
        String password,  
        AccountType accountType) {

            this.userName    = userName;
            this.password    = password;

            this.status      = AccountStatus.ACTIVE;
            this.accountType = accountType;

            this.dateCreated = LocalDateTime.now();
        }
    
    // for loading from storage
    public Account(
        String userName,
        String password,
        AccountType accountType,
        AccountStatus status,
        LocalDateTime dateCreated) {

            this.userName = userName;
            this.password = password;

            this.accountType = accountType;
            this.status = status;

            this.dateCreated = dateCreated;
    }

    /*______________________ACCOUNT GETTERS__________________________________*/

    // get userName
    public String getUserName() {
        return userName;
    }

    // get password
    public String getPassword() {
        return password;
    }

    // get dateCreated
    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    // get status
    public AccountStatus getStatus() {
        return status;
    }

    // get accountType
    public AccountType getAccountType() {
        return accountType;
    }

    /*_______________________ACCOUNT SETTERS_________________________________*/

    // set account status
    public void setAccountStatus(AccountStatus status) {
        this.status = status;
    }

/*     // ________TEST_________ 

   
    public static void main(String[] args) {
        Account account = new Account("user1", "password1",
        AccountType.STUDENT);
        System.out.println("Username: " + account.getUserName());
        System.out.println("Password: " + account.getPassword());
        System.out.println("Date Created: " + account.getDateCreated());
        System.out.println("Status: " + account.getStatus());
        System.out.println("Account Type: " + account.getAccountType());

        // Change status to LOCKED
        account.setAccountStatus(AccountStatus.LOCKED);
        System.out.println("Updated Status: " + account.getStatus());
    } */
    
    
}
