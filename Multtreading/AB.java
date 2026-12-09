package Multtreading;

public class AB {
    public static void main(String[] args) {
        a1 a=new a1();
        b1 b=new b1();

        a.start();
        b.start();
    }
}
