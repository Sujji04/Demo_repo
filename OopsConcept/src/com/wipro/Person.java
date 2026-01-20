package com.wipro;

//Parent class
class Person {

 // Private variables (Encapsulation)
 private String name;
 private int age;

 // Setter method for name
 public void setName(String name) {
     this.name = name;
 }

 // Setter method for age
 public void setAge(int age) {
     this.age = age;
 }

 // Getter method for name
 public String getName() {
     return name;
 }

 // Getter method for age
 public int getAge() {
     return age;
 }

 // Method to be overridden (Polymorphism)
 public void display() {
     System.out.println("Person details");
 }
}

//Child class (Inheritance)
class Employee extends Person {

 private double salary;

 // Setter for salary
 public void setSalary(double salary) {
     this.salary = salary;
 }

 // Getter with type casting
 public int getSalary() {
     return (int) salary; // Explicit type casting
 }

 // Overriding parent method
 @Override
 public void display() {
     System.out.println("Employee details");
 }
}

//Main class
 class MainProgram{

 public static void main(String[] args) {

     // Wrapper class example (Autoboxing)
     Integer totalEmployees = 2;

     // Array of objects
     Employee[] employees = new Employee[totalEmployees];

     // Loop (Control statement)
     for (int i = 0; i < employees.length; i++) {
         employees[i] = new Employee();
     }

     // Setting values using setter methods
     employees[0].setName("Amit");
     employees[0].setAge(25);
     employees[0].setSalary(35000.75);

     employees[1].setName("Neha");
     employees[1].setAge(28);
     employees[1].setSalary(42000.50);

     // Polymorphism using parent reference
     for (Employee emp : employees) {

         Person p = emp;  // Upcasting

         p.display();

         // Control statement
         if (p.getAge() > 26) {
             System.out.println("Senior Employee");
         } else {
             System.out.println("Junior Employee");
         }

         System.out.println("Name: " + p.getName());
         System.out.println("Age: " + p.getAge());
         System.out.println("Salary: " + emp.getSalary());
         System.out.println("----------------------");
     }
 }
}
