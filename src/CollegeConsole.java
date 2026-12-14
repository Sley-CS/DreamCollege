

import java.io.*;
import java.nio.file.*;
import java.time.*;
import java.util.*;

/** Simple console-based DreamCollege with text-file Storage. */

public class CollegeConsole {
    /*______________COLLEGE CONSTRUCTOR_____________________________________ */
    public CollegeConsole() {}

    /*_________________COLLEGE DATA_________________________________________ */

    private static final Path DATA = CollegeStorage.DATA;
    private final CollegeStorage storage = new CollegeStorage();
    private final EnrollmentStorage enrollmentStorage = new EnrollmentStorage(storage);
    private final ConsoleInput console = new ConsoleInput(new Scanner(System.in));
    private final Map<String, Person> people = new HashMap<>();
    private final Map<String, Course> courses = new HashMap<>();
    private final Properties logins = new Properties();

/*_________________COLLEGE METHODS__________________________________________ */

    // Set up the initial administrator account.
    public static void main(String[] args) {
        try {
            CollegeConsole college = new CollegeConsole();
            if (args.length == 1 && args[0].equals("--setup-admin")) college.setupAdmin();
            else college.run();
        }
        catch (Exception e) { System.out.println("Startup error: " + e.getMessage()); }
    }

    // Create the data folders and load existing data into memory.
    private void startup() throws IOException {
        for (String dir : new String[]{
                "Students",
                "Professors",
                "Staff",
                "Admins",
                "Courses",
                "Grades",
                "Logins",
                "Counters",
                "Archives/Students",
                "Archives/Professors",
                "Archives/Staff",
                "Archives/Courses"
            }
        ) {Files.createDirectories(DATA.resolve(dir));}//body of for_loop
        
        //get credentials from login file.
        Path loginFile = DATA.resolve("Logins/credentials.properties");
        if (Files.exists(loginFile)) logins.putAll(storage.read(loginFile));
        for (AccountType type : AccountType.values()) {
            /*//a DirectoryStream allows java to iterate over entries in a dir
            //ex: data/Students/
                        STU000001/
                        STU000002/
                        STU000003/
            */ 
            try (DirectoryStream<Path> dirs = 
                    Files.newDirectoryStream(storage.folder(type))
                ) {
                for (Path dir : dirs) if (Files.isDirectory(dir)) {
                    Person person = storage.loadPerson(dir, logins);
                    people.put(storage.idOf(person), person);
                }
            }
        }

        //load Courses folder
        try (DirectoryStream<Path> files = 
            /* Load all .txt files in the Courses directory * is a filter*/
                Files.newDirectoryStream(DATA.resolve("Courses"), "*.txt")) {
            for (Path file : files) {
                Properties p = storage.read(file);
                Department dept = new Department(
                    storage.property(p,"department"), 
                    storage.property(p,"departmentCode")
                );
                Course course = new Course(
                    storage.property(p,"name"),
                    storage.property(p,"code"),
                    Integer.parseInt(storage.property(p,"credits")),
                    dept
                );
                courses.put(course.getCourseCode(),course);
            }
        }
    }


    // Main loop method for the  app
    private void run() throws IOException {
        startup();
        while (true) {
            MenuScreens.mainMenu();
            switch (console.ask("Choice")) {
                case "1" -> register();
                case "2" -> login();
                case "3" -> listCourses();
                case "0" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    // Run manually once from the local terminal, not from the public registration menu.
    private void setupAdmin() throws IOException {
       
        //create the data folders and load existing data into memory.
        startup();//RUN STARTUPFIRST TO check if an admin already exists

        //CHHECK IF ANY OF THE PERSONS IS AN ADMIN
        for (Person p : people.values()) if (p instanceof Admin) {
            System.out.println("An administrator already exists."); return;
        }

        //ELSE, CREATE THE FIRST ADMINISTRATOR ACCOUNT
        System.out.println("Create the first administrator account.");
        //read username from input, repeat until non-empty
        String username = console.required("Admin username");

        //check if username already exists, NO DUPLICATES SINCE WERE USING A DICT
        if (logins.containsKey(username)) 
            throw new IOException("Username already exists.");

        //read password from input, repeat until non-empty
        String password = console.required("password");

        //get 1st name, last name frm input
        String first = console.required("First name"), 
               last = console.required("Last name");

        //get date of birth from input, repeat until non-empty
        LocalDate dob = LocalDate.parse(console.required("Birth date YYYY-MM-DD"));
        //get contact info from input
        ContactInfo contact = new ContactInfo(
            console.required("Email"), 
            console.required("Phone"), 
            console.required("Address")
        );
        //get next available admin ID from storage
        String id = storage.nextId(AccountType.ADMIN, people);

        //build the new admin
        Admin admin = new Admin(
            first,
            last,
            dob,
            contact,
            new Account(username,password,AccountType.ADMIN),
            id
        );
        //save the new admin to storage
        storage.savePerson(admin);
        //save the new admin's logins infos in RAM
        logins.setProperty(username, password);
        //save the logins info to the credentials.properties file (ROM)
        storage.save(DATA.resolve("Logins/credentials.properties"), logins);
        System.out.println("Administrator created: " + id);
    }

    // Register a new user account and save it to storage.
    private void register() {
        try {
            //ask user for account type
            System.out.println("1. Student  2. Professor  3. Staff");
            AccountType type = switch (console.ask("Type")) {
                case "1" -> AccountType.STUDENT;
                case "2" -> AccountType.PROFESSOR;
                case "3" -> AccountType.STAFF;
                default -> null;
            };
            //user must select a valid account type, if not return to main menu
            if (type == null) { System.out.println("Invalid type."); return; }

            //get user's username
            String username = console.required("Username");
            //check if procvided username already eexists
            if (logins.containsKey(username)) { 
                System.out.println("Username already taken."); return;
            }
            //get user's password
            String password = console.required("Password");

            //get user's 1st name and last anme
            String first = console.required("First name"), 
                   last = console.required("Last name");
            // et date of birth
            LocalDate dob = LocalDate.parse(console.required("Birth date YYYY-MM-DD"));
            //getcontact info from user and build it at the same time
            ContactInfo contact = new ContactInfo(
                console.required("Email"),
                console.required("Phone"),
                console.required("Address")
            );
            //get additional details depedning on the person's type
            String detail;
            if (type == AccountType.STUDENT) {
                detail = console.required("Major");
            } else if (type == AccountType.PROFESSOR) {
                detail = console.required("Degree");
            } else{
                detail = console.required("Role");
            }
            
            //get next available ID for the person's type
            String id = storage.nextId(type, people);
            //create account object
            Account account = new Account(username,password,type);

            //create person object based on the account type
            Person person = switch (type) {
                case STUDENT -> new Student(first,last,dob,contact,account,id,detail);
                case PROFESSOR -> new Professor(first,last,dob,contact,account,id,detail);
                case STAFF -> new Staff(first,last,dob,contact,account,id,detail);
                default -> throw 
                    new IllegalArgumentException("Invalid account type: " + type);
            };
            //save the person to storage.
            storage.savePerson(person);
            //save logins info in RAM 
            logins.setProperty(username,password);
            //save logins info to the credentials.properties file (ROM)
            storage.save(DATA.resolve("Logins/credentials.properties"), logins);
            // register user in memory (RAM)
            people.put(id,person);
            System.out.println("Registered: " + id);
        } catch (Exception e) { 
            System.out.println("Registration failed: " + e.getMessage()); 
        }
    }

    // login registered member.
    private void login() {

        //ask user for username and password
        String username = console.ask("Username"), 
               password = console.ask("Password");

        //check if the provided credentials are valid
        if (!password.equals(logins.getProperty(username))) { 
            System.out.println("Invalid password."); 
            return; //to method caller, run().menu
        }
        // if passord is valid. get member assiociated with given usename.
        for (Person p : people.values()) 
            if (p.getAccount().getUserName().equals(username)) {
                
                //if an account is not active do not allow login.
                if (p.getAccount().getStatus() != AccountStatus.ACTIVE) { 
                    System.out.println("Account not active."); 
                    return; 
                }
                //if account is active, show member HOME menu
                home(p);
                //return to main menu after member logs out 
                return;// qit the loop and return to the main menu in run()
            }
        //if no member found for given username&password, show error mssg
        System.out.println("No member found for these credentials.");
    }

    // Show member menu based on the person's type.
    private void home(Person p) {
        while (true) {
            System.out.println("\nWELCOME " + p.getFullName());

            //display menu depending on who is loggedin
            MenuScreens.memberMenu(p);

            //prompt for choice
            String choice = console.ask("Choice");
            if (choice.equals("0")) return;//logout and return to main menu in run()
            try {
                if (p instanceof Student s) studentMenu(s, choice);
                else if (p instanceof Professor pr) professorMenu(pr, choice);
                else if (p instanceof Staff) { 
                    if (choice.equals("1")) 
                        profile(p); 
                    else if (choice.equals("2")) 
                        settings(p);
                    else System.out.println("Invalid choice."); 
                    }
                 //since its none of them, must be an admin.
                else adminMenu(choice);
            } catch (Exception e) {
                 System.out.println("Something went wrong: " + e.getMessage()); 
                }
        }
    }

    // Show the person's profile info.
    private void profile(Person p) {
        //show the person's profile info
        System.out.println(
            "ID: " + storage.idOf(p) + 
            "\nName: " + p.getFullName() + 
            "\nDOB: " + p.getDateOfBirth()
        );
        //show the person's contact info
        System.out.println(p.getContactInfo().getContactInfo());
    }


    // Show the person's settings.
    private void settings(Person p) throws IOException {
        //show settings menu
        System.out.println("1. Update contact  2. Change password  0. Back");
        
        //prompt for choice
        String choice = console.ask("Choice");
        if (choice.equals("1")) {
            // Update contact info
            ContactInfo c = p.getContactInfo();
            c.setEmail(console.required("Email")); 
            c.setPhone(console.required("Phone")); 
            c.setAddress(console.required("Address"));

            //save the updated contact info to storage
            storage.savePerson(p); 
            System.out.println("Contact updated.");

        } else if (choice.equals("2")) {
            // Change password
            String newPassword = console.required("New password");
            logins.setProperty(p.getAccount().getUserName(), newPassword);
            //save the updated password to storage
            storage.save(DATA.resolve("Logins/credentials.properties"), logins);
            System.out.println("Password updated.");
        }
    }

    // Show the student's enrollments and grades.
    private void showEnrollments(Student s, boolean gradesOnly) throws IOException {
        /* showEnrollments(student, false);==Display all saved enrollments.
        * showEnrollments(student, true);==Display only enrollments withgrades.
        */

        Properties e = enrollmentStorage.enrollments(s.getStudentId());
        
        //if there are no enrollments, show a message
        if (e.isEmpty()) 
            {System.out.println("No enrollments."); return;}
        
        /* //THEN, iterate over the enrollments and display them
        //IF e is empty, then there're no propery names to iterate over, 
        // so the loop will not run. */
        for (String code : e.stringPropertyNames()) {
            /* //stringPropertyNames() belongs to the Properties class. it returns
            //a set of all the property names(the keys) in the Properties object. 
            // including the default properties.
            //Set<String> */
            
            String grade = e.getProperty(code);
           if (!gradesOnly) {
               System.out.println(code + " | Grade: " + grade);
           }
           else if (!grade.equals("NONE")) {
                    System.out.println(code + " | Grade: " + grade);
            }
        }
    }

    // Show the student's menu.
    private void studentMenu(Student s, String choice) throws IOException {
        switch (choice) {
            case "1" -> showEnrollments(s, false);
            case "2" -> showEnrollments(s, true);
            case "3" -> {
                //show courses and prompt for course code to enroll
                listCourses(); 
                String code = console.required("Course code to enroll").toUpperCase();

                //check if the course code exists in the courses map(the college)
                if (!courses.containsKey(code)) { 
                    System.out.println("Course not found."); 
                    return; //return to student menu in home() method
                }
                /* //load the student's enrollments from storage
                //if data/Students/STU000001/enrollments.txt is empty, an empty 
                // prop object is returned, if its not it reads its contents into a prop. */
                Properties e = enrollmentStorage.enrollments(s.getStudentId());

                //check if the student is already enrolled in the course
                if (e.containsKey(code)) {
                     System.out.println("Already enrolled."); 
                      return; 
                }
                //if not enrolled, add the course code to the student's 
                // enrollments with grade "NONE"
                e.setProperty(code,"NONE"); //same as e.setProperty("CS120", "NONE");

                /* //save the updated enrollments to storage
                //enrollmentStorage.enrollmentFile("STU000001") returns
                //data/Students/STU000001/enrollments.txt */
                storage.save(enrollmentStorage.enrollmentFile(s.getStudentId()),e);
                //show confirmation message
                System.out.println("Enrolled in " + code);
            }
            case "4" -> profile(s); // Show the student's profile
            case "5" -> settings(s);// Show the student's settings
            default -> System.out.println("Invalid choice.");
            // here, studentMEnu() finishes & coontrol returns to home() which 
            // displays the student menu again, til student quit by entering 0.
        }
    }


    private void professorMenu(Professor p,String choice) throws IOException {
        switch (choice) {
            case "1" -> { 
                //show courses and prompt for course code to assign grades
                listCourses();
                System.out.println("1. Assign grade  \n0. Back");

                //prompt for choice
                if (console.ask("Choice").equals("1")) {

                    //prompt for student ID and course code to assign grade
                    String id = console.required("Student ID");

                    //check if the student ID exists in the people map(the college)
                    if (!(people.get(id) instanceof Student)) { 
                        System.out.println("Student not found."); 
                        return; //return to professor menu in home() method
                    }

                    //Id provided exists.
                    //get course code from input and convert it to uppercase
                    String code = console.required("Course code").toUpperCase();
                    /* //load the student's enrollments from storage
                    //data/Students/STU000125/enrollments.txt */
                    Properties e = enrollmentStorage.enrollments(id);

                    //check if student is enrolled
                    if (!e.containsKey(code)) { 
                        System.out.println("Student not enrolled."); 
                        return; 
                    }

                    //since student is enrolled, get the grade.
                    String grade = console.required("Grade A/B/C/D/F").toUpperCase();

                    try { 
                        Grade.valueOf(grade); //if invalid , will throw excepttion
                    } catch (IllegalArgumentException ex) { 
                        System.out.println("Invalid grade."); 
                        return; 
                    }
                    //update grade
                    e.setProperty(code, grade); 
                    //save the updated enrollments to storage
                    storage.save(enrollmentStorage.enrollmentFile(id), e);
                    System.out.println("Grade saved.");
                }
            }
            case "2" -> profile(p); // Show prof's profile
            case "3" -> settings(p); // Show pro's settings
            default -> System.out.println("Invalid choice.");
        }
    }
   
   // Show the list of available courses.
    private void listCourses() {
        if (courses.isEmpty()) 
            System.out.println("No courses available.");

        for (Course c : courses.values()) 
            System.out.println(
        c.getCourseCode() + " | " + c.getCourseName() + " | " + c.getCredits() + " credits"
        );
    }


    // Show the admin's menu.
    private void adminMenu(String choice) throws IOException {
        switch (choice) {
            //show all members in the college
            case "1" -> { 
                for (Person p : people.values()) 
                    System.out.println(storage.idOf(p) + " | " + p.getFullName()); 
                }

            //show all courses, add, etc.    
            case "2" -> {
                System.out.println(
                    "1. Add course\n" + 
                    "2. List courses\n" + 
                    "3. Archive course"
                );
                switch (console.ask("Choice")) {
                    case "1" -> {
                        //prompt for course details and add it to the college
                        String code = console.required("Course code").toUpperCase();
                        
                        /* //code.matches("[A-Z0-9_-]+") with matches belongs to Sting class.
                        //It checks whether the entire string matches a regular expression.
                        //[] A character class that matches any single character in the set.
                        //A-Z matches any uppercase letter, 
                        // 0-9 matches any digit, 
                        // _ matches an underscore,
                        // - matches a hyphen.
                        // + means one or more of the preceding element, 
                        // so it checks if the code has at least 1 character. 
                        // it litterally Does the entire course code contain one or more 
                        // characters, all of which are uppercase letters, digits, underscores, 
                        // or hyphens?
                        // CS101-valid, CS-101-valid, CS_101_valid
                        //CS 101- invalid, CS@123-invalid, ""-invalid */
                        if (courses.containsKey(code) || !code.matches("[A-Z0-9_-]+")) { 
                            System.out.println("Invalid/duplicate code."); 
                            return; 
                        }

                        //prompt for course details and create a new course
                        String name = console.required("Course name");
                        int credits = Integer.parseInt(console.required("Credits"));

                        //prompt for department details and create a new department
                        String department = console.required("Department"), 
                               deptCode = console.required("Department code");

                        //create a Properties object to store the course details       
                        Properties props = new Properties();

                        //create course propertis
                        props.setProperty("code",code); 
                        props.setProperty("name",name); 
                        props.setProperty("credits",Integer.toString(credits));
                        props.setProperty("department",department); 
                        props.setProperty("departmentCode",deptCode);

                        //save the course  to storage
                        storage.save(DATA.resolve("Courses").resolve(code + ".txt"),props);
                        //add the course to the courses map(the college)
                        courses.put(code,new Course(name,code,credits,new Department(department,deptCode)));
                    }
                    //show all courses in the college
                    case "2" -> listCourses();

                    //archive a course
                    case "3" -> {
                        //get course code.
                        String code = console.required("Course code").toUpperCase();

                        //get source path of the course file in the Courses folder
                        //if codde="CS101", then source=data/Courses/CS101.txt
                        Path source = DATA.resolve("Courses").resolve(code + ".txt");

                        //check if the course file exists, if not show error message
                        if (!Files.exists(source)) { 
                            System.out.println("Not found."); 
                            return; 
                        }
                        //create the Archives/Courses folder if it doesn't exist
                        //if source=data/Courses/CS101.txt, 
                        // then destination=data/Archives/Courses/CS101.txt
                        Files.move(
                            source,DATA.resolve("Archives/Courses").resolve(code + ".txt"));

                        //remove the course from the courses map(the college)
                        courses.remove(code);
                    }
                }
            }

            //Archiving a member.
            case "3" -> {
                //prompt for member ID to archive
                String id = console.required("Member ID");

                //check if the member ID exists in the people map(the college)
                Person p = people.get(id);

                //if the member ID does not exist, show error message
                if (p == null) { 
                    System.out.println("Not found."); 
                    return; 
                }
                //get the account type of the member to determine the archive folder
                AccountType type = p.getAccount().getAccountType();

                //determine the archive folder based on the account type
                String archive = switch (type) {
                     case STUDENT -> "Students"; 
                     case PROFESSOR -> "Professors"; 
                     case STAFF -> "Staff"; 
                     case ADMIN -> "Admins"; 
                    };

                //move the member's folder to the appropriate archive folder
                Path destination = DATA.resolve("Archives").resolve(archive);
                Files.createDirectories(destination);

                //move member's folder
                Files.move(storage.folder(type).resolve(id), destination.resolve(id));

                //remove the member from the people map(the college) and logins map
                people.remove(id);

                //remove the member's login credentials from the logins map and 
                // save it to storage
                logins.remove(p.getAccount().getUserName());

                //saving updated login file to storage
                storage.save(DATA.resolve("Logins/credentials.properties"),logins);

                //show confirmation message
                System.out.println("Archived " + id);
            }
            //return to the admin menu in home() method
            default -> System.out.println("Invalid choice.");
        }
    }
}
