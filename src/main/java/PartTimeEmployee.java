//parttimemployee.class
//parttimeemployee.java

public class PartTimeEmployee extends Employee {

     // The hourly rate for the part time employee
    private double hourlyRate;

   // The total hours worked by the part time employee
    private int hoursWorked;

     /**
     * Constructor to initialize a PartTimeEmployee object
     * calls the superclass (Employee) constructor to set the name and id
     * also initializes hourlyRate and hoursWorked specific to PartTimeEmployee
     */
     public PartTimeEmployee(String name, int id, double hourlyRate, int hoursWorked) {
        super(name, id); // Call to employee constructor
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
      }

    public double getHourlyRate() {
        return hourlyRate;
      }

     public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
      }

     public int getHoursWorked() {
        return hoursWorked;
     }

     public void setHoursWorked(int hoursWorked) {
         this.hoursWorked = hoursWorked;
     }

      // calculates the salary for the part time employee

      public double calculateSalary() {
          return hourlyRate * hoursWorked;
      }
     /**
     * Displays the details of the part time employee
     inclusing name, id, hourly rate, total hours worked, and calculated salary
     */
      @Override
      public void displayDetails() {
            System.out.println("---- Part Time Employee Details ----");
            System.out.println("Name: " + getName());
            System.out.println("ID: " + getId());
            System.out.println("Hourly Rate: $" + String.format("%.2f", hourlyRate));
            System.out.println("Hours Worked: " + hoursWorked);
            System.out.println("Total Salary: $" + String.format("%.2f", calculateSalary()));
    }
}
