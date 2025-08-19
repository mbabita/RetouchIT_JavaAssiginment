package OOPS;

    //3.Create a class Animal with a method sound(). Create a subclass Dog that inherits from
    //Animal and prints "Dog barks"

class Animal{
    void sound(){
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Animal{
    @Override
    void sound() {
            System.out.println("Dog barks");
    }
}
public class MainAnimal {

    public static void main(String[] args) {

        Dog d = new Dog();

        d.sound();

    }
}
