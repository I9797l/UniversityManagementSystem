import java.util.ArrayList;
import java.util.Scanner;

public class UniversityManagementSystem {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        ArrayList<Employee> employees = new ArrayList<>();
        ArrayList<Course> courses = new ArrayList<>();
        
        initializeSampleData(courses);

        while (true) {
            System.out.println("\n----- University Management System -----\n");
            System.out.println("1. Add Student");
            System.out.println("2. Add Full-time Employee");
            System.out.println("3. Add Part-time Employee");
            System.out.println("4. Display All Records");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\n--- You chose: Add Student ---");
                    System.out.print("Enter student name: ");
                    String name = input.nextLine();

                    System.out.print("Enter student ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    if (isIdExists(id, students, employees)) {
                        System.out.println("Error: ID " + id + " already exists! Please use a unique ID.\n");
                        break;
                    }

                    System.out.print("Enter course: ");
                    String course = input.nextLine();

                    System.out.print("Enter grade (0-100): ");
                    double grade = input.nextDouble();
                    input.nextLine();

                    if (grade < 0 || grade > 100) {
                        System.out.println("Invalid grade! Must be between 0 and 100.");
                        break;
                    }

                    Student s = new Student(name, id, course, grade);
                    students.add(s);
                    System.out.println("Student added successfully!\n");
                    break;

                case 2:
                    System.out.println("\n--- You chose: Add Full-time Employee ---");
                    System.out.print("Enter Employee name: ");
                    String ftName = input.nextLine();

                    System.out.print("Enter Employee ID: ");
                    int ftId = input.nextInt();
                    input.nextLine();

                    if (isIdExists(ftId, students, employees)) {
                        System.out.println("Error: ID " + ftId + " already exists! Please use a unique ID.\n");
                        break;
                    }

                    System.out.print("Enter monthly salary: ");
                    double salary = input.nextDouble();
                    input.nextLine();

                    FullTimeEmployee ftEmployee = new FullTimeEmployee(ftName, ftId, salary);
                    employees.add(ftEmployee);
                    System.out.println("Full-time employee added successfully!\n");
                    break;

                case 3:
                    System.out.println("\n--- You chose: Add Part-time Employee ---");
                    System.out.print("Enter Employee name: ");
                    String ptName = input.nextLine();

                    System.out.print("Enter Employee ID: ");
                    int ptId = input.nextInt();
                    input.nextLine();

                    if (isIdExists(ptId, students, employees)) {
                        System.out.println("Error: ID " + ptId + " already exists! Please use a unique ID.\n");
                        break;
                    }

                    System.out.print("Enter hourly rate: ");
                    double hourlyRate = input.nextDouble();
                    input.nextLine();

                    System.out.print("Enter hours worked: ");
                    int hoursWorked = input.nextInt();
                    input.nextLine();

                    PartTimeEmployee ptEmployee = new PartTimeEmployee(ptName, ptId, hourlyRate, hoursWorked);
                    employees.add(ptEmployee);
                    System.out.println("Part-time employee added successfully!\n");
                    break;

                case 4:
                    System.out.println("\n--- You chose: Display All Records ---");
                    if (students.isEmpty() && employees.isEmpty()) {
                        System.out.println("No records yet.\n");
                    } else {
                        System.out.println("\n--- All Records ---");
                        for (Student student : students) {
                            student.displayDetails();
                            System.out.println();
                        }
                        for (Employee employee : employees) {
                            employee.displayDetails();
                            System.out.println();
                        }
                    }
                    break;

                case 5:
                    System.out.println("\n--- You chose: Exit ---");
                    System.out.println("Goodbye!");
                    input.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid option! Please try again.");
                    break;
            }
        }
    }

    private static void initializeSampleData(ArrayList<Course> courses) {
        courses.add(new Course("Computer Programming"));
        courses.add(new Course("Web Development"));
        courses.add(new Course("Database Systems"));
        courses.add(new Course("Artificial Intelligence"));
        
        System.out.println("Sample Courses Initialized\n");
        System.out.println("Loading sample courses...\n");
        System.out.println("- Computer Programming");
        System.out.println("- Web Development");
        System.out.println("- Database Systems");
        System.out.println("- Artificial Intelligence\n");
        
        System.out.println("Sample courses loaded successfully!");
        System.out.println("\n----------------------------------------\n");
    }

    private static boolean isIdExists(int id, ArrayList<Student> students, ArrayList<Employee> employees) {
        for (Student student : students) {
            if (student.getId() == id) {
                return true;
            }
        }
        for (Employee employee : employees) {
            if (employee.getId() == id) {
                return true;
            }
        }
        return false;
    }
}
