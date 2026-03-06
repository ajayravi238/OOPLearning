package abstractClassAndMethod;

public class Main {
    public static void main(String[] args) {
        // Can't be instantiated
        // AbstractClassAndMethod obj = new AbstractClassAndMethod();

        AbstractClassAndMethodImplementation obj = new AbstractClassAndMethodImplementation();
        System.out.println(obj.a);
        obj.print();

        obj.useMe();
    }
}
