package Multtreading;

public class a1 extends Thread {
    public void run(){
        for (int i = 0; i < 10; i++) {
            System.out.println("A1");
        }
    }
}
