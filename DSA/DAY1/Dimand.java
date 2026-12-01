package DSA.DAY1;

public class Dimand {
    public static void main(String[] args) {
        int n=8;
        for(int i=1;i<=n/2;i++){
            for(int j=n/2-i;j>=1;j--){
                System.out.print(" ");
            }
            for(int k=1;k<=i*2-1;k++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n/2-1;i>=1;i--){
            for(int j=n/2-i;j>=1;j--){
                System.out.print(" ");
            }
            for(int k=1;k<=i*2-1;k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
