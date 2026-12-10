package Multtreading;

public class YZ {
    public static void main(String[] args) {
        Y1 y=new Y1();
        Y2 z=new Y2();

        Thread t1=new Thread(y);
        Thread t2=new Thread(z);

        t1.start();
        t2.start();
    }
}
