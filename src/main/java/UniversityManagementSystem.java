import java.util.ArrayList;
import java.util.Scanner;

// UniversityManagementSystem class: This class represents the main application for managing university records.
// It contains the main method and handles user interactions through a menu-driven interface.
public class UniversityManagementSystem {

   // Main method: This is the entry point of the Java application. It initializes the system,
    // displays a menu, and handles user choices in a loop until the user chooses to exit.
    public static void main(String[] args) {
        // Create a Scanner object for reading user input
        Scanner input = new Scanner(System.in);

        // Create an ArrayList to store Student objects dynamically as they are added

        // Start a loop to display the menu and handle user choices
        ArrayList<Student> students =new ArrayList<>();
      while (true) {
        // Display the menu options
        System.out.println("\n University Management System ");
        System.out.println("1. Add Student");
        System.out.println("2. Add Full-time Employee");
        System.out.println("3. Add Part-time Employee");
        System.out.println("4. Display All Records");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");

          // Read the user's choice as an integer
          int choice = input.nextInt();
          input.nextLine(); // Consume the newline character left by nextInt()

         // Handle the user's choice using a switch statement

        switch (choice) {
          case 1:
              //Prompt user for student details and create a new Student object
              System.out.print("Enter student name: ");
              String name = input.next();

              System.out.print("Enter age: ");
              int age = input.nextInt();

              System.out.print("Enter student ID: ");
              String id = input.next();

              System.out.print("Enter major: ");
              String major = input.next();
              input.nextLine();

              System.out.print("Enter average (0-100): ");
              double avg = input.nextDouble();

               // Validation: grade must be between 0 and 100
               if (grade < 0 || grade > 100) {
                   System.out.println("Invalid grade! Must be between 0 and 100.");
                   break;
               }

              // Create a new Student object with the provided details
              Student s = new Student(name, age, id, major, avg);
              // Add the Student object to the ArrayList
              students.add(s);                                   
              System.out.println("Student added successfully!\n");
              break;

            case 2: // Full-time Employee
               System.out.print("Enter Employee name: ");
               String name = scanner.nextLine();

               System.out.print("Enter Employee ID: ");
               String id = scanner.nextLine();

               System.out.print("Enter Employee monthly salary: ");
               double salary = scanner.nextDouble();
               scanner.nextLine(); // consume newline

              FullTimeEmployee ftEmployee = new FullTimeEmployee(name, id, salary);
                       // Code to store or process ftEmployee
              break;

            case 3: // Part-time Employee
               System.out.print("Enter Part-time Employee name: ");
               String name = scanner.nextLine();

               System.out.print("Enter Part-time Employee ID: ");
               String id = scanner.nextLine();

               System.out.print("Enter hourly rate: ");
               double hourlyRate = scanner.nextDouble();

               System.out.print("Enter hours worked: ");
               int hoursWorked = scanner.nextInt();
               scanner.nextLine(); // consume newline

               PartTimeEmployee ptEmployee = new PartTimeEmployee(name, id, hourlyRate, hoursWorked);
                       // Store or process ptEmployee
               break;
               }

              System.out.println("Part-time employee added successfully!\n");
              break;

            case 4:
              // Check if there are any records in the list; if not, display a message
              if (records.isEmpty()) {
                  System.out.println("No records yet.\n");
              } else {
                  // Display all records
                  System.out.println("\n--- All Records ---");
                  // Loop through each Person in the ArrayList and display their details
                  for (Person p : records) {
                      p.displayDetails();
                      System.out.println(); // Add a blank line between records
                  }
              }
              break;

            case 5:
              // Exit the program
              System.out.println("Goodbye!");
              input.close(); // Close the scanner
              System.exit(0); // Terminate the program
              break;

            default:
              // Display an error message for invalid choices
              System.out.println("Invalid option! Please try again.");
              break;
            }
        }
    }
}

            // toString method: Returns a string representation of the UniversityManagementSystem object
            @Override
            public String toString() {
            return "UniversityManagementSystem []";
    }
}
