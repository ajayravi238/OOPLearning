// Class - Collections of Variables and Methods
public class classAndObject {
    // Variables
    String name;
    int rollNo;

    // Methods
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
    }

    // Main method
    public static void main(String[] args) {
        // Object
        classAndObject obj = new classAndObject();
        obj.name = "Ajay";
        obj.rollNo = 121;
        obj.display();
    }
}