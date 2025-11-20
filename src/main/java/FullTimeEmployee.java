//FulltimeEmployee.java
public class FullTimeEmployee extends Employee {
   //  The fixed monthly salary for the full time employee
    private double monthlySalary;

  //  Constructor to initialize a FullTimeEmployee object

    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id); //  Call to employee constructor
        this.monthlySalary = monthlySalary;
    }

    public double calculateSalary() {
        return monthlySalary;
    }

    public void displayDetails() {
        System.out.println("---- Full Time Employee Details ----");  
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Monthly Salary: $" + String.format("%.2f", calculateSalary()));
    }
}  
