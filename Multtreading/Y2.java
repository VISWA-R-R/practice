package Multtreading;

public class Y2 implements Runnable{
    @Override
    public void run() {
        for (int i = 6; i <= 10; i++) {
            System.out.println(i);
        }
    }
}
