// Student class: Represents a student, extends Person
public class Student extends Person {
    private String course;
    private double grade;

    public Student(final String name, final int id, final String course, final double grade) {
        super(name, id);
        this.course = course;
        this.grade = grade;
    }

    // Method to check if the student passed
    public boolean isPass() {
      return grade >= 50;
  }

    @Override
      public void displayDetails() {
        final String status = isPass() ? "Pass" : "Fail";
        System.out.println("---- Student Details ----");
        System.out.println("Name   : " + getName());
        System.out.println("ID     : " + getId());
        System.out.println("Course : " + course);
        System.out.println("Grade  : " + grade);
        System.out.println("Status : " + status);
    }

  public String getCourse() {
    return course;
  }

  public void setCourse(final String course) {
    this.course = course;
  }

  public double getGrade() {
    return grade;
  }

  public void setGrade(final double grade) {
    this.grade = grade;
  }
}
