package constructor;

public class Sample {
    int id;
    double marks;

    // Default Constructor
    Sample() {
        System.out.println("This is default constructor");
    }

    // Parameterized Constructor
    Sample(int num, double mark) {
        System.out.println("This is parameterized constructor");
        id = num;
        marks = mark;
    }
}
