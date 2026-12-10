package Multtreading;

public class XY {
    public static void main(String[] args) {
        X1 x=new X1();
        X2 y=new X2();

        Thread t1= new Thread(x);
        Thread t2= new Thread(y);

        t1.start();
        t2.start();

    }
}
