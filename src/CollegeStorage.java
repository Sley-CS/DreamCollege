
// this class takes care of file paths, member records, and ID counters

import java.io.*;
import java.nio.file.*;
import java.time.*;
import java.util.*;


public class CollegeStorage {

    /*____________COLLEGE STORAGE ATTRIBUTES________________________________ */

    // the root folder for all data files
    // it creates a Path object representing the relative path data
    public static final Path DATA = Path.of("data");


    /*____________COLLEGE STORAGE METHODS___________________________________ */

    //  get a property value from a Properties object, 
    //  throw IOException if missing
    public String property(Properties p, String key) throws IOException {
        String value = p.getProperty(key);
        if (value == null) throw new IOException("Missing " + key);
        return value;
    }


    //  read a Properties file from a Path
    public Properties read(Path path) throws IOException {
        Properties p = new Properties();
        try (InputStream in = Files.newInputStream(path)) { p.load(in); }
        return p;
    }


    //  save a Properties object to a Path
    public void save(Path path, Properties p) throws IOException {
        Files.createDirectories(path.getParent());

        //create a temp file and save its path.
        Path temp = Files.createTempFile(path.getParent(), "save-", ".tmp");
        
        try {
            //write the properties to the temp file.
            try (OutputStream out = Files.newOutputStream(temp)) { 
                p.store(out, "DreamCollege"); 
           }
/*            //move the temp file to the target path, replacing if it exists.
           //say temp=data/Students/STU000001/save-847392.tmp
           //say path=data/Students/STU000001/profile.txt
           //the following line will move the temp file to the target path, 
           // replacing if it exists. if  destination path exists,
           //the option requests that it be replaced.
           //it also changes the file name from save-847392.tmp to profile.txt */
            Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING);

          //remove the temp file if it remains. in case writinng failed.
        } finally { Files.deleteIfExists(temp); }
    }


    // Create a folder for a given account type
    public Path folder(AccountType type) {
        return DATA.resolve(switch (type) {
            case STUDENT -> "Students"; case PROFESSOR -> "Professors";
            case STAFF -> "Staff"; case ADMIN -> "Admins";
        });
    }

    // Get the ID of a person based on their type
    public String idOf(Person person) {
        if (person instanceof Student s) return s.getStudentId();
        if (person instanceof Professor p) return p.getProfessorId();
        if (person instanceof Staff s) return s.getStaffId();
        return 
            ((Admin) person).getAdminId();//if none of the above, must be Admin
    }


    // Generate the next ID for a given account type
    public String nextId(AccountType type, Map<String, Person> people) throws IOException {
        // Determine the prefix based on the account type
        String prefix = switch (type) {
            case STUDENT -> "STU"; case PROFESSOR -> "PRF";
            case STAFF -> "STF"; case ADMIN -> "ADM";
        };
        // Create a path to the counter file for the given prefix
        Path path = DATA.resolve("Counters").resolve(prefix + "_last_id.txt");
        //initialize last id to 0. incase there're no members, or no counter file.
        int last = 0;
        // If the counter file exists, read the last ID from it
        if (Files.exists(path)) {
            try { last = Integer.parseInt(Files.readString(path).trim()); }
            catch (NumberFormatException e) { 
                throw new IOException("Invalid counter: " + path, e); 
            }
        }
        // get the highest ID.
        for (String id : people.keySet()) if (id.startsWith(prefix)) {
            try { last = Math.max(last, Integer.parseInt(id.substring(3))); }
            catch (NumberFormatException ignored) {/*ignore invalid IDs*/}
        }//because int size is 2,147,483,647
        if (last == Integer.MAX_VALUE) throw new IOException("ID limit reached");
        //create the next id, write it to the counter file, and return it.
        int next = last + 1;
        Files.createDirectories(path.getParent());
        Files.writeString(path, Integer.toString(next));
        return prefix + String.format("%06d", next);
    }

    // Save person's data to appropriate folder based on their account type
    public void savePerson(Person person) throws IOException {
        //get type of prson
        String id = idOf(person);
        //get the account of the person
        Account a = person.getAccount();
        //create a folder person based on their account type.
        Path dir = folder(a.getAccountType()).resolve(id);
        //Properties object to store the person's profile info.
        Properties profile = new Properties();
        profile.setProperty("id", id);
        profile.setProperty("firstName", person.getFirstName());
        profile.setProperty("lastName", person.getLastName());
        profile.setProperty("dob", person.getDateOfBirth().toString());
        if (person instanceof Student s) profile.setProperty("detail", s.getMajor());
        if (person instanceof Professor p) profile.setProperty("detail", p.getDegree());
        if (person instanceof Staff s) profile.setProperty("detail", s.getRole());
        //save profile.
        save(dir.resolve("profile.txt"), profile);
        //create contact
        Properties contact = new Properties();
        contact.setProperty("email", person.getContactInfo().getEmail());
        contact.setProperty("phone", person.getContactInfo().getPhone());
        contact.setProperty("address", person.getContactInfo().getAddress());
        //save contact
        save(dir.resolve("contact.txt"), contact);
        //create account
        Properties account = new Properties();
        account.setProperty("username", a.getUserName());
        account.setProperty("type", a.getAccountType().name());
        account.setProperty("status", a.getStatus().name());
        account.setProperty("created", a.getDateCreated().toString());
        //save account
        save(dir.resolve("account.txt"), account);
    }

    // Loadperson's data from appropriate folder based on their account type
    public Person loadPerson(Path dir, Properties logins) throws IOException {

        //load person's data from the appropriate folder based on their account type
        Properties p = read(dir.resolve("profile.txt"));
        Properties c = read(dir.resolve("contact.txt"));
        Properties a = read(dir.resolve("account.txt"));
        String     id = property(p,"id");
        String     username = property(a,"username");
        AccountType type = AccountType.valueOf(property(a,"type"));

        /* //check if saved infos match the dir containing it
        //dir = Path.of("data/Students/STU000001")
        //dir.getFileName()=STU000001
        //.toString()="STU000001"
        //therefore "STU000001".equals("STU000001") is true
        //Folder name: STU000001, Saved ID: STU000999
        //"STU000001".equals("STU000999") is false, so it throws an IOException */
        if (!dir.getFileName().toString().equals(id) 
            || !dir.getParent().equals(folder(type))
            /* //dir = Path.of("data/Students/STU000001");
            //dir.getParent() = Path.of("data/Students");=data/Students
            //type = AccountType.STUDENT;
            //folder(type) = Path.of("data/Students");=data/Students
            //therefore dir.getParent().equals(folder(type)) is true */
        ) throw new IOException("Mismatched record: " + dir);

        //retreve the password from the logins properties using the username
        String password = logins.getProperty(username);
        if (password == null) 
            throw new IOException("Missing login for " + username);

        //retieve/reconstructing account object from the saved properties
        Account account = new Account(
            username, 
            password, 
            type,
            AccountStatus.valueOf(property(a,"status")), 
            LocalDateTime.parse(property(a,"created"))
        );

        //create contact info
        ContactInfo contact = new ContactInfo(
            property(c,"email"),
            property(c,"phone"),
            property(c,"address")
        );

        //retrieve first name, last name, from the profile properties
        String first = property(p,"firstName"), 
               last = property(p,"lastName");
        //retrieve dob from profile properties and parse it into LocalDate
        LocalDate dob = LocalDate.parse(property(p,"dob"));
        String detail = p.getProperty("detail", "");
        return switch (type) {
            case STUDENT -> new Student(first,last,dob,contact,account,id,detail);
            case PROFESSOR -> new Professor(first,last,dob,contact,account,id,detail);
            case STAFF -> new Staff(first,last,dob,contact,account,id,detail);
            case ADMIN -> new Admin(first,last,dob,contact,account,id);
        };
    }
}
