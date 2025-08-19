package OOPS;
  //2.Create a class Student with a public variable name. In the main method, create an object
  //of Student and print the name.

class Student1 {
    public String name;
}

public class MainName {
    public static void main(String[] args) {
        Student s = new Student();

        s.name = "Brunda";

        System.out.println("Student Name: " + s.name);
    }
}
