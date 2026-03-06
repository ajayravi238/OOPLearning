package Interface;

public interface Father {
    // Default method
    default void talk() {
        System.out.println("Talking");
    }

    // Abstract method
    abstract void eat();
}
