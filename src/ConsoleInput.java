

import java.util.Scanner;


public class ConsoleInput {

    /*______ATTRIBUTE______________________*/

    private final Scanner input; // final to avoid accidental reassignment
                                // like input = new Scanner(System.in);


    /*______CONSTRUCTOR_________________ */

    public ConsoleInput(Scanner input) { 
        this.input = input; 
    }

    /*______METHODS_____________________ */

    //read input and remove leading and trailing whitespace
    public String ask(String label) {
        System.out.print(label + ": ");
        return input.nextLine().trim();
    }

    //read input and remove leading and trailing whitespace,
    // repeat until non-empty
    public String required(String label) {
        String value;
        do {
            value = ask(label);
            if (value.isEmpty()) System.out.println("Required field.");
        } while (value.isEmpty());
        return value;
    }

/*     //_______TEST___________________________
    public static void main(String[] args) {
        ConsoleInput console = new ConsoleInput(new Scanner(System.in));
        String name = console.required("Name");
        System.out.println("Hello, " + name);
    } */
}
