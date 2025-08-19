package OOPS;

      //Create a class Shape with a method draw(). Create two subclasses Circle
      //and Square that override the draw() method. In the main method, use a
      //Shape reference to call the methods.
      //[Using Polymorphism]

class Shape {
    void draw() {
        System.out.println("Drawing a shape");
    }
}
class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a circle");

    }
}
class Square extends Shape{
    @Override
    void draw() {
        System.out.println("Drawing a square");
    }
}
public class ShapeTest {
    public static void main(String[] args) {
        Shape s;

        s = new Circle();
        s.draw();

        s = new Square();
        s.draw();
    }
}
