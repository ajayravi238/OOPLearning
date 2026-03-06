package hierarchicalInheritance;

public class Main {
    public static void main(String[] args) {
        Son s = new Son();
        System.out.println(s.gender);
        s.print();

        Daughter d = new Daughter();
        System.out.println(d.gender);
        d.print();
    }
}
