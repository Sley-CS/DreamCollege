import java.io.*;
import java.nio.file.*;
import java.util.*;

/** Reads and writes student enrollment and grade. */
public class EnrollmentStorage {
    /*_______________ENROLLMENT STORAGE ATTRIBUTE___________________________*/

    private final CollegeStorage storage;

    /*_____________ENROLLMENT STORAGE CONSTRUCTOR_____________________________*/

    public EnrollmentStorage(CollegeStorage storage) { 
        this.storage = storage; 
    }

    /*_____________ENROLLMENT STORAGE METHODS_____________________________*/

    // Get the path to a student's enrollment file based on their ID
    // The file is in the student's folder and named enrollments.txt
    public Path enrollmentFile(String studentId) {
        if (!studentId.matches("STU[0-9]{6,}")) 
            throw new IllegalArgumentException("Invalid ID");
        return 
            CollegeStorage.DATA.resolve("Students")
                                .resolve(studentId)
                                .resolve("enrollments.txt");
    }

    // Load a student's enrollments from their enrollment file
    // If the file does not exist, return an empty Properties object
    public Properties enrollments(String id) throws IOException {

        Path path = enrollmentFile(id);
        return Files.exists(path) ? storage.read(path) : new Properties();
    }

/*     //___________test___________________________
    public static void main(String[] args) throws IOException {
        //create a CollegeStorage object
        CollegeStorage storage = new CollegeStorage();
        //create an EnrollmentStorage object
        EnrollmentStorage enrollmentStorage = new EnrollmentStorage(storage);
        //load the enrollments for a student with ID STU000001
        Properties enrollments = enrollmentStorage.enrollments("STU000001");
        System.out.println(enrollments);
    } */
}

