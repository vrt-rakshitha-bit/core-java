package svpcet;

public class superk {

    class A {
        void run() {
            System.out.println("hello");
        }
    }

    class B extends A {
        void stop() {
            System.out.println("hi");
        }
    }

    class C extends B {
        void dance() {
            System.out.println("dancing");
        }
    }

    public static void main(String args[]) {

        superk obj = new superk();
        superk.C c = obj.new C();

        c.run();
        c.stop();
        c.dance();
    }
}