//  Emplyee.java  
//  Abstract subclass of Person representing general emplyee
//  No extra attributes here but it enforces that subclasses implemnt calculatSalary () 
public abstract class Employee extends Person {

  //  Constructor to initialize an  Employee object 
   public Employee(String name,  int id) {
      super(name, id);
   }

  //  Abstract method to calculate tha salary of the employee

  public abstract double calculateSalary();
}
