package runnableInterface;

public class Cake implements Runnable {
    @Override
    public void run() {
        System.out.println("Making Ingredient " + Thread.currentThread().getId());
        System.out.println("Preparing " + Thread.currentThread().getId());
        System.out.println("Ready! " + Thread.currentThread().getId());
    }
}
