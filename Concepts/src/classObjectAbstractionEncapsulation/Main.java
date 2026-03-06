package classObjectAbstractionEncapsulation;

public class Main {
    public static void main(String[] args) {
        classAndObject obj = new classAndObject();
        obj.setValues("Ajay", 12);
        // obj.name; // private variable so can't be accessed
        obj.display();

        classAndObject obj1 = new classAndObject();
        obj.setValues("Moni", 15);
        obj.display();
    }
}