package svpcet;
class Animal {

    void display() {
        System.out.println("dog");
    }
}

class Dog extends Animal {

    void run() {
        System.out.println("cat");
    }
}

class Cat extends Animal {

    void stop() {
        System.out.println("Animal");
    }
}

public class hierarchicalinheritance {

    public static void main(String args[]) {

        Dog d = new Dog();
        Cat c = new Cat();

        d.display();
        d.run();
        c.stop();
    }
}
