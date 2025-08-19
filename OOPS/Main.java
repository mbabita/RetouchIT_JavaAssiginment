package OOPS;
  //1.Write a Java program to create a class Student with data members name, rollNumber, and
  //marks.
  //Create objects of the class and display the details of two students.

class Student{
    String name;
    int rollNumber;
    float marks;

    void display(){
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
    }
}
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Shreya";
        s1.rollNumber = 1;
        s1.marks = 99.0f;

        Student s2 = new Student();
        s2.name = "Pintu";
        s2.rollNumber = 2;
        s2.marks = 90.0f;

        s1.display();
        s2.display();
    }
}
