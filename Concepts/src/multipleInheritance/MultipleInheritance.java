package multipleInheritance;

public class MultipleInheritance implements Father, Mother {
    public void eat() {
        System.out.println("Eating");
    }

    public void talk() {
        System.out.println("Talking");
    }

    public void sleep() {
        System.out.println("Sleeping");
    }

    public static void main(String[] args) {
        MultipleInheritance obj = new MultipleInheritance();
        obj.eat();
        obj.sleep();
        obj.talk();
    }
}
