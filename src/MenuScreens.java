

/** Prints the menus; does not modify application data. */

public class MenuScreens {
    // Print the main menu
    public static void mainMenu() {
        System.out.println(
            "\n=== DREAM COLLEGE ===\n" +
            "1. Register\n" +
            "2. Login\n" +
            "3. List courses\n" +
            "0. Exit"
        );
    }

    // Print the member menu based on the person's type
    public static void memberMenu(Person p) {
        // student menu
        if (p instanceof Student)
            System.out.println(
                "1. My Classes\n" +
                "2. Grades\n" +
                "3. Enrollment\n" +
                "4. My Profile\n" +
                "5. Settings\n" +
                "0. Logout"
            );
            // professor menu
        else if (p instanceof Professor)
            System.out.println(
                "1. My Courses\n" +
                "2. My Profile\n" +
                "3. Settings\n" +
                "0. Logout"
            );
            // staff menu
        else if (p instanceof Staff)
            System.out.println(
                "1. My Profile\n" +
                "2. Settings\n" +
                "0. Logout"
            );
            // admin menu
        else System.out.println(
            "1. Members\n" +
            "2. Courses\n" +
            "3. Archive member\n" +
            "0. Logout"
        );
    }
}
