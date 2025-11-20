// Person class: Abstract base class for all persons in the system
abstract class Person {
    private String name;
    private int id;

    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() { return name; }
    public int getId() { return id; }

    // Abstract method to display details, to be overridden in subclasses
    public abstract void displayDetails();
}
