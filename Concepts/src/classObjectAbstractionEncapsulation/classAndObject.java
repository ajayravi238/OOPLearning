package classObjectAbstractionEncapsulation;

// Encapsulation
public class classAndObject {
    // Abstraction
    private String name;
    int id;

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Id: " + id);
    }

    public void setValues(String str, int num) {
        name = str;
        id = num;
    }
}
