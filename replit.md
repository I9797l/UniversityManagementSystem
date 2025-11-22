# University Management System

## Overview

This is a console-based Java application for managing university records including students and employees. The system allows users to add students, full-time employees, and part-time employees, then display all records. Built with Java 11 and Maven for dependency management.

## User Preferences

Preferred communication style: Simple, everyday language.

## System Architecture

### Application Structure

This is a console application built using Java with an object-oriented design pattern:
- **Main Application**: UniversityManagementSystem.java - Entry point with menu-driven interface
- **Base Classes**: Person.java (abstract base), Employee.java (abstract employee base)
- **Entity Classes**: Student.java, FullTimeEmployee.java, PartTimeEmployee.java
- **Data Storage**: In-memory ArrayLists for runtime storage

### Key Design Patterns

- **Inheritance**: Person → Student, Person → Employee → (FullTimeEmployee, PartTimeEmployee)
- **Polymorphism**: Abstract displayDetails() method implemented by all concrete classes
- **Encapsulation**: Private fields with getter/setter methods
- **Template Method**: Abstract calculateSalary() in Employee class

### Build & Run

- **Build Tool**: Maven (pom.xml configured for Java 11)
- **Compilation**: `mvn clean compile`
- **Execution**: `java -cp target/classes UniversityManagementSystem`
- **Workflow**: Automated via "Run Application" workflow

## Recent Changes

### November 22, 2025
- Added automatic sample data initialization with 4 students and technology courses
- Sample students: Wajd AlShehri, Lara AlZahrani, Shadn AlFaris, Sara AlQahtani
- Technology courses: Computer Programming, Web Development, Database Systems, Artificial Intelligence

### November 21, 2025
- Added duplicate ID prevention across all students and employees
- Added option confirmation messages to display user's choice before input
- Fixed multiple syntax errors in UniversityManagementSystem.java
- Fixed missing brace in PartTimeEmployee.getHoursWorked()
- Updated pom.xml to Java 11 for compatibility
- Configured Maven workflow for automatic build and run
- Cleaned up root directory (removed unused Main.class)

## Libraries & Frameworks

- Java Standard Library (java.util.Scanner, java.util.ArrayList)
- Maven for dependency management
- JUnit 4.12 (testing framework, currently not in use)
