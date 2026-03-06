package runnableInterface;

public class Threading {
    public static void main(String[] args) {
        int cakeCount = 4;
        for(int i=0; i<cakeCount; i++) {
            Cake cake = new Cake();
            Thread thread = new Thread(cake);
            thread.start();
        }
    }
}
