package constructor;

public class Construct {
    public static void main(String[] args) {
        Sample obj = new Sample();
        System.out.println(obj.id);
        System.out.println(obj.marks);

        Sample obj1 = new Sample(71, 80);
        System.out.println(obj1.id);
        System.out.println(obj1.marks);
    }
}
