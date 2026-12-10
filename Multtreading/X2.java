package Multtreading;

public class X2 implements Runnable {
    @Override
    public void run(){
        for(int i=11;i<=20;i++){
            System.out.println(i);
            try {
                Thread.sleep(2000);
                
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }
}
